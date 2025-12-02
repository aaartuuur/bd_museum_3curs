package models;

public class Exhibit {
    private Integer id;
    private String name;
    private String description;
    private String creationPeriod;
    private String author;
    private Integer hallId;

    public Exhibit() {}

    public Exhibit(Integer id, String name, String description, String creationPeriod,
                   String author, Integer hallId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.creationPeriod = creationPeriod;
        this.author = author;
        this.hallId = hallId;
    }

    public Integer getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCreationPeriod() { return creationPeriod; }
    public void setCreationPeriod(String creationPeriod) { this.creationPeriod = creationPeriod; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getHallId() { return hallId; }
    public void setHallId(Integer hallId) { this.hallId = hallId; }

    @Override
    public String toString() {
        return "Exhibit{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", creationPeriod='" + creationPeriod + '\'' +
                ", author='" + author + '\'' +
                ", hallId=" + hallId +
                '}';
    }
}
