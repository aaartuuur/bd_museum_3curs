package models;

public class Hall {
    private Integer id;
    private String number;
    private String name;
    private String type;
    private String description;

    public Hall() {}

    public Hall(Integer id, String number, String name, String type, String description) {
        this.id = id;
        this.number = number;
        this.name = name;
        this.type = type;
        this.description = description;
    }

    public Integer getId() { return id; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }


    @Override
    public String toString() {
        return "Hall{" +
                "id=" + id +
                ", number='" + number + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
