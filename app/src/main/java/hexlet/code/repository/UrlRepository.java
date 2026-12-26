package hexlet.code.repository;

import hexlet.code.model.Url;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class UrlRepository extends BaseRepository {
    public UrlRepository(DataSource dataSource){
        super(dataSource);
    }


    public void save(Url url){
        String sql = "INSERT INTO urls (name, created_at) VALUES (?, ?)";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, url.getName());
            stmt.setTimestamp(2, url.getCreatedAt());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()){
                if(keys.next()){
                    url.setId(keys.getLong(1));
                }
            }
        }catch (SQLException e){
            throw  new RuntimeException(e);
        }
    }
    public List<Url> findAll(){
        String sql = "SELECT id, name, created_at FROM urls ORDER BY id";
        List<Url> urls = new ArrayList<>();

        try(Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()){
            while (rs.next()) {
                Long id = rs.getLong("id");
                String name = rs.getString("name");
                Timestamp createdAt = rs.getTimestamp("created_at");
                Url url = new Url(name, createdAt);
                url.setId(id);
                urls.add(url);
            }
            return  urls;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
