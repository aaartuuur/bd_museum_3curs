import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import models.Hall;
import models.Exhibition;
import models.Exhibit;
import models.ExhibitParticipation;

public class MuseumDatabase {
    private ArrayList<Hall> halls;
    private ArrayList<Exhibition> exhibitions;
    private ArrayList<Exhibit> exhibits;
    private ArrayList<ExhibitParticipation> participations;

    private Integer hallIdCounter = 1;
    private Integer exhibitionIdCounter = 1;
    private Integer exhibitIdCounter = 1;
    private Integer participationIdCounter = 1;

    Random rnd = new Random();

    private List<String> hallNumbers = Arrays.asList("A101", "B205", "C304", "D102", "E201", "F301");
    private List<String> hallNames = Arrays.asList("Главный зал", "Зал древностей", "Выставочный зал",
            "Зал современного искусства", "Исторический зал", "Научный зал");
    private List<String> hallTypes = Arrays.asList("Постоянная экспозиция", "Временная выставка",
            "Интерактивный зал", "Специализированный зал");
    private List<String> hallDescriptions = Arrays.asList(
            "Просторный зал с естественным освещением",
            "Зал с климат-контролем для древних артефактов",
            "Современный зал с мультимедийным оборудованием",
            "Традиционный музейный зал с витринами"
    );

    private List<String> exhibitionNames = Arrays.asList(
            "Шедевры эпохи Возрождения",
            "Древние цивилизации",
            "Современное искусство XXI века",
            "Научные открытия",
            "История мореплавания",
            "Космические исследования"
    );
    private List<String> countries = Arrays.asList("Россия", "Франция", "Италия", "Германия", "США", "Япония");
    private List<String> cities = Arrays.asList("Москва", "Париж", "Рим", "Берлин", "Нью-Йорк", "Токио");
    private List<String> venues = Arrays.asList("Главный музей", "Выставочный центр", "Галерея искусств",
            "Национальный музей", "Культурный центр");
    private List<String> responsibles = Arrays.asList(
            "Иванов А.С.", "Петрова М.К.", "Сидоров В.П.",
            "Кузнецова О.Л.", "Смирнов Д.И.", "Васильева Е.С."
    );

    private List<String> exhibitNames = Arrays.asList(
            "Статуя Венеры", "Картина 'Звездная ночь'", "Древний свиток",
            "Научный прибор XIX века", "Космический скафандр", "Рукопись XV века",
            "Археологическая находка", "Скульптура 'Мыслитель'", "Фотография 1900-х",
            "Редкая монета", "Исторический костюм", "Технический чертеж"
    );
    private List<String> creationPeriods = Arrays.asList(
            "XV век", "XVI век", "XVII век", "XVIII век", "XIX век",
            "XX век", "Древний мир", "Средневековье", "Современность"
    );
    private List<String> authors = Arrays.asList(
            "Неизвестный автор", "Леонардо да Винчи", "Винсент ван Гог",
            "Микеланджело", "Пабло Пикассо", "Сальвадор Дали",
            "Клод Моне"
    );

    public MuseumDatabase() {
        this.halls = new ArrayList<>();
        this.exhibitions = new ArrayList<>();
        this.exhibits = new ArrayList<>();
        this.participations = new ArrayList<>();
        generateInitialData();
    }

    private void generateInitialData() {
        generateHalls();
        generateExhibitions();
        generateExhibits();
        generateParticipations();
    }

    private void generateHalls() {
        for (int i = 0; i < 6; i++) {
            Hall hall = new Hall(
                    hallIdCounter,
                    hallNumbers.get(i % hallNumbers.size()),
                    hallNames.get(i % hallNames.size()),
                    hallTypes.get(i % hallTypes.size()),
                    hallDescriptions.get(i % hallDescriptions.size())
            );
            halls.add(hall);
            hallIdCounter++;
        }
    }

    private void generateExhibitions() {
        long currentTime = System.currentTimeMillis();
        long dayInMillis = 24 * 60 * 60 * 1000;

        for (int i = 0; i < 5; i++) {
            java.util.Date startDate = new java.util.Date(currentTime + (i * 30 * dayInMillis));
            java.util.Date endDate = new java.util.Date(startDate.getTime() + (60 * dayInMillis));

            Exhibition exhibition = new Exhibition(
                    exhibitionIdCounter,
                    exhibitionNames.get(i % exhibitionNames.size()),
                    startDate,
                    endDate,
                    countries.get(i % countries.size()),
                    cities.get(i % cities.size()),
                    venues.get(i % venues.size()),
                    responsibles.get(i % responsibles.size())
            );
            exhibitions.add(exhibition);
            exhibitionIdCounter++;
        }
    }

    private void generateExhibits() {
        for (int i = 0; i < 12; i++) {
            Integer randomHallId = halls.get(rnd.nextInt(halls.size())).getId();

            Exhibit exhibit = new Exhibit(
                    exhibitIdCounter,
                    exhibitNames.get(i % exhibitNames.size()),
                    "Описание экспоната: " + exhibitNames.get(i % exhibitNames.size()),
                    creationPeriods.get(rnd.nextInt(creationPeriods.size())),
                    authors.get(rnd.nextInt(authors.size())),
                    randomHallId
            );
            exhibits.add(exhibit);
            exhibitIdCounter++;
        }
    }

    private void generateParticipations() {
        for (int i = 0; i < 8; i++) {
            Exhibit randomExhibit = exhibits.get(rnd.nextInt(exhibits.size()));
            Exhibition randomExhibition = exhibitions.get(rnd.nextInt(exhibitions.size()));

            ExhibitParticipation participation = new ExhibitParticipation(
                    participationIdCounter,
                    randomExhibit.getId(),
                    randomExhibition.getId()
            );
            participations.add(participation);
            participationIdCounter++;
        }
    }

    public ArrayList<Hall> getHalls() { return halls; }
    public ArrayList<Exhibition> getExhibitions() { return exhibitions; }
    public ArrayList<Exhibit> getExhibits() { return exhibits; }
    public ArrayList<ExhibitParticipation> getParticipations() { return participations; }
}
