package hexlet.code;
import gg.jte.ContentType;
import gg.jte.TemplateEngine;
import gg.jte.resolve.ResourceCodeResolver;
import hexlet.code.model.Url;
import hexlet.code.repository.UrlRepository;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import io.javalin.rendering.template.JavalinJte;

import java.net.URI;
import java.net.URISyntaxException;

import javax.sql.DataSource;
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
                ctx.json(urls);
            });
            config.routes.post("/urls", ctx -> {
                String name = ctx.formParam("url");
                try{
                    URI uri = new URI(name);
                    if (uri.getScheme() != null
                            && (uri.getScheme().equals("http") || uri.getScheme().equals("https"))
                            && uri.getHost() != null) {
                        Url url = new Url(name, new Timestamp(System.currentTimeMillis()));
                        urlRepository.save(url);
                        ctx.redirect("/urls");
                    } else {
                        ctx.sessionAttribute("flash", "Некорректный URL");
                        ctx.redirect("/");
                    }
                }catch ( URISyntaxException e){
                    ctx.sessionAttribute("flash", "Некорректный URL");
                    ctx.redirect("/");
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
