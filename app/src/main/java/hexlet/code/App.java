package hexlet.code;
import hexlet.code.model.Url;
import hexlet.code.repository.UrlRepository;
import io.javalin.Javalin;

import javax.sql.DataSource;
import java.sql.Timestamp;
import java.util.List;


public class App {

    public static Javalin getApp(){

        DataSource dataSource =  DataBaseConfig.getDataSource();
        UrlRepository urlRepository = new UrlRepository(dataSource);
        var app = Javalin.create(config -> {
            config.bundledPlugins.enableDevLogging();

            config.routes.get("/", ctx -> ctx.result("Hello, World!"));

            config.routes.get("/urls", ctx -> {
                List<Url> urls = urlRepository.findAll();
                ctx.json(urls);
            });
            config.routes.post("/urls", ctx -> {
                String name = ctx.formParam("name");
                Url url = new Url(name, new Timestamp(System.currentTimeMillis()));
                urlRepository.save(url);
                ctx.redirect("/urls");
            });
        });


        return app;
    }


    public static void main(String[] args){

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "7070"));

        var app = getApp();
        app.start(port);
    }
}
