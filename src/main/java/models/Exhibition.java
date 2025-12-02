package models;

import java.util.Date;

public class Exhibition {
    private Integer id;
    private String name;
    private Date startDate;
    private Date endDate;
    private String country;
    private String city;
    private String venue;
    private String responsible;

    public Exhibition() {}

    public Exhibition(Integer id, String name, Date startDate, Date endDate,
                      String country, String city, String venue, String responsible) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.country = country;
        this.city = city;
        this.venue = venue;
        this.responsible = responsible;
    }

    public Integer getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getResponsible() { return responsible; }
    public void setResponsible(String responsible) { this.responsible = responsible; }

    @Override
    public String toString() {
        return "Exhibition{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", country='" + country + '\'' +
                ", city='" + city + '\'' +
                ", venue='" + venue + '\'' +
                ", responsible='" + responsible + '\'' +
                '}';
    }
}
