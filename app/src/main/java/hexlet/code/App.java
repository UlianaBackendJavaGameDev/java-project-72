package hexlet.code;
import gg.jte.ContentType;
import gg.jte.TemplateEngine;
import gg.jte.resolve.ResourceCodeResolver;
import hexlet.code.model.Url;
import hexlet.code.repository.UrlRepository;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import io.javalin.rendering.template.JavalinJte;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import java.lang.IllegalArgumentException;

import javax.sql.DataSource;
import java.net.URL;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class App {

    public static Javalin getApp(){

        DataSource dataSource =  DataBaseConfig.getDataSource();
        UrlRepository urlRepository = new UrlRepository(dataSource);
        var app = Javalin.create(config -> {
            config.bundledPlugins.enableDevLogging();

            config.routes.get("/", ctx -> {
                Map<String, Object> model = new HashMap<>();
                model.put("title", "Анализатор страниц");
                model.put("flash", ctx.consumeSessionAttribute("flash"));
                ctx.render("index.jte", model);
            });

            config.routes.get("/urls", ctx -> {
                List<Url> urls = urlRepository.findAll();
                Map<String, Object> model = new HashMap<>();
                model.put("title", "Список URL");
                model.put("urls", urls);
                ctx.render("urls.jte", model);
            });


            config.routes.get("/urls/{id}", ctx -> {
                Long id =  ctx.pathParamAsClass("id", Long.class).get();
                Url url = urlRepository.findById(id);
                if(url == null){
                    ctx.status(404);
                    return;
                }
                Map<String, Object> model = new HashMap<>();
                model.put("title", "Список URL");
                model.put("url", url);
                ctx.render("url.jte", model);




            });
            config.routes.post("/urls", ctx -> {
                String name = ctx.formParam("url");
                try{
                    URI uri = new URI(name);


                    boolean isValid = uri.getScheme() != null
                            && (uri.getScheme().equals("http") || uri.getScheme().equals("https"))
                            && uri.getHost() != null;

                    if(!isValid){
                        Map<String, Object> model = new HashMap<>();
                        model.put("title", "Анализатор страниц");
                        model.put("flash", "Некорректный URL");
                        ctx.status(422).render("index.jte", model);
                        return;
                    }

                    URL url = uri.toURL();
                    String normalized = url.getProtocol() + "://" + url.getHost();

                    if(url.getPort() != -1){
                        normalized += ":" + url.getPort();
                    }

                    Url parsedUrl = new Url(normalized, new Timestamp(System.currentTimeMillis()));

                    List<Url> existing = urlRepository.findByName(normalized);
                    if(!existing.isEmpty()){
                        ctx.sessionAttribute("flash", "Страница уже существует");
                        ctx.redirect("/urls/" + existing.get(0).getId());
                    }else{
                        urlRepository.save(parsedUrl);
                        ctx.sessionAttribute("flash", "Страница успешно добавлена");
                        Long id = parsedUrl.getId();

                        if(id == null){
                            id = urlRepository.findByName(normalized).get(0).getId();
                        }
                        ctx.redirect("/urls/" + id);
                    }




                }catch ( URISyntaxException | MalformedURLException | IllegalArgumentException e){
                    Map<String, Object> model = new HashMap<>();
                    model.put("title", "Анализатор страниц");
                    model.put("flash", "Некорректный URL");
                    ctx.status(422).render("index.jte", model);
                    return;
                }
            });
            config.fileRenderer(new JavalinJte(createTemplateEngine()));
            config.staticFiles.add("/static", Location.CLASSPATH);
        });


        return app;
    }

    private static TemplateEngine createTemplateEngine(){
        ClassLoader classLoader =  App.class.getClassLoader();
        ResourceCodeResolver codeResolver = new ResourceCodeResolver("templates", classLoader);
        TemplateEngine templateEngine = TemplateEngine.create(codeResolver, ContentType.Html);
        return templateEngine;
    }


    public static void main(String[] args){

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "7070"));

        var app = getApp();
        app.start(port);
    }
}
