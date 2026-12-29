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
    public List<Url> findByName(String name){
        String sql = "SELECT * FROM urls WHERE name = ?";
        List<Url> result = new ArrayList<>();
        try(Connection conn = dataSource.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Url url = new Url(rs.getString("name"), rs.getTimestamp("created_at"));
                url.setId(rs.getLong("id"));
                result.add(url);
            }
        }catch (SQLException e){
            throw  new RuntimeException(e);
        }
        return result;
    }
    public Url findById(Long id){
        String sql = "SELECT * FROM urls WHERE id = ?";
        try(Connection conn = dataSource.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Url url = new Url(rs.getString("name"), rs.getTimestamp("created_at"));
                url.setId(rs.getLong("id"));
                return url;
            }
        }catch (SQLException e){
            throw  new RuntimeException(e);
        }
        return null;
    }
}
