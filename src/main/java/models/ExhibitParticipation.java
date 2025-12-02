package models;

public class ExhibitParticipation {
    private Integer id;
    private Integer exhibitId;
    private Integer exhibitionId;

    public ExhibitParticipation() {}

    public ExhibitParticipation(Integer id, Integer exhibitId, Integer exhibitionId) {
        this.id = id;
        this.exhibitId = exhibitId;
        this.exhibitionId = exhibitionId;
    }

    public Integer getId() { return id; }

    public Integer getExhibitId() { return exhibitId; }
    public void setExhibitId(Integer exhibitId) { this.exhibitId = exhibitId; }

    public Integer getExhibitionId() { return exhibitionId; }
    public void setExhibitionId(Integer exhibitionId) { this.exhibitionId = exhibitionId; }


    @Override
    public String toString() {
        return "ExhibitParticipation{" +
                "id=" + id +
                ", exhibitId=" + exhibitId +
                ", exhibitionId=" + exhibitionId +
                '}';
    }
}
