package hexlet.code.model;

import java.sql.Timestamp;
import java.util.Objects;

public class Url {

    private Long id;
    private String name;
    private Timestamp createdAt;



    public Url(String name, Timestamp createdAt){
        this.name = name;
        this.createdAt = createdAt;
    }

    public String getName() {
        return name;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Url url = (Url) o;
        return Objects.equals(name, url.name) && Objects.equals(createdAt, url.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, createdAt);
    }

    @Override
    public String toString() {
        return "Url{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
