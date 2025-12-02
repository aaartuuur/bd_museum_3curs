import controllers.ExhibitController;
import controllers.ExhibitParticipationController;
import controllers.ExhibitionController;
import controllers.HallController;
import models.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Console {
    private final Scanner scanner;
    private final HallController hallController;
    private final ExhibitionController exhibitionController;
    private final ExhibitController exhibitController;
    private final ExhibitParticipationController participationController;

    public Console(HallController hallController, ExhibitionController exhibitionController,
                   ExhibitController exhibitController, ExhibitParticipationController participationController) {
        this.scanner = new Scanner(System.in);
        this.hallController = hallController;
        this.exhibitionController = exhibitionController;
        this.exhibitController = exhibitController;
        this.participationController = participationController;
    }

    public void start(){
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ МУЗЕЯ ===");
        System.out.println("1. Управление залами");
        System.out.println("2. Управление выставками");
        System.out.println("3. Управление экспонатами");
        System.out.println("4. Управление участием экспонатов в выставках");
        System.out.println("0. Выход");
        System.out.print("Выберите раздел: ");

        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> manageHalls();
            case 2 -> manageExhibitions();
            case 3 -> manageExhibits();
            case 4 -> manageParticipations();
            case 0 -> System.exit(0);
            default -> {
                System.out.println("Неверный выбор! Попробуйте снова.");
                start();
            }
        }
    }

    // === УПРАВЛЕНИЕ ЗАЛАМИ ===
    private void manageHalls() {
        System.out.println("\n=== УПРАВЛЕНИЕ ЗАЛАМИ ===");
        System.out.println("1. Создать зал");
        System.out.println("2. Показать все залы");
        System.out.println("3. Найти зал по ID");
        System.out.println("4. Обновить зал");
        System.out.println("5. Удалить зал");
        System.out.println("0. Назад");
        System.out.print("Выберите действие: ");

        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> createHall();
            case 2 -> showAllHalls();
            case 3 -> findHallById();
            case 4 -> updateHall();
            case 5 -> deleteHall();
            case 0 -> start();
            default -> {
                System.out.println("Неверный выбор!");
                manageHalls();
            }
        }
        manageHalls();
    }

    private void createHall(){
        System.out.println("\nСОЗДАНИЕ НОВОГО ЗАЛА");
        System.out.print("Введите ID зала: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();

        if(hallController.getById(id) != null){
            System.out.println("Зал с таким id уже есть!");
            return;
        }

        System.out.print("Введите номер зала: ");
        String number = scanner.nextLine();

        System.out.print("Введите название зала: ");
        String name = scanner.nextLine();

        System.out.print("Введите тип зала: ");
        String type = scanner.nextLine();

        System.out.print("Введите описание зала: ");
        String description = scanner.nextLine();

        Hall hall = new Hall(id, number, name, type, description);
        try {
            hallController.create(hall);
            Hall created = hallController.getById(id);
            System.out.println("Создано: " + created);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showAllHalls(){
        System.out.println("\nВСЕ ЗАЛЫ");
        ArrayList<Hall> halls = hallController.getAll();
        if (halls.isEmpty()) {
            System.out.println("Залы не найдены");
        } else {
            for (Hall hall: halls){
                System.out.println(hall);
            }
        }
    }

    private void findHallById(){
        System.out.print("Введите ID зала: ");
        int id = scanner.nextInt();
        Hall hall = hallController.getById(id);
        if (hall != null) {
            System.out.println(hall);
        } else {
            System.out.println("Зал не найден");
        }
    }

    private void updateHall(){
        System.out.print("Введите ID зала для обновления: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if(hallController.getById(id)==null){
            System.out.println("Такого зала нет");
            return;
        }

        System.out.print("Новый номер зала: ");
        String number = scanner.nextLine();

        System.out.print("Новое название: ");
        String name = scanner.nextLine();

        System.out.print("Новый тип: ");
        String type = scanner.nextLine();

        System.out.print("Новое описание: ");
        String description = scanner.nextLine();

        Hall hall = new Hall(id, number, name, type, description);
        try {
            hallController.update(hall);
            System.out.println("Зал успешно обновлен");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteHall() {
        System.out.print("Введите ID зала для удаления: ");
        int id = scanner.nextInt();

        Hall hall = hallController.getById(id);
        if (hall != null) {
            try {
                hallController.delete(id);
                System.out.println("Зал с ID " + id + " удален успешно");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Зал с ID " + id + " не найден");
        }
    }

    // === УПРАВЛЕНИЕ ВЫСТАВКАМИ ===
    private void manageExhibitions() {
        System.out.println("\n=== УПРАВЛЕНИЕ ВЫСТАВКАМИ ===");
        System.out.println("1. Создать выставку");
        System.out.println("2. Показать все выставки");
        System.out.println("3. Найти выставку по ID");
        System.out.println("4. Обновить выставку");
        System.out.println("5. Удалить выставку");
        System.out.println("0. Назад");
        System.out.print("Выберите действие: ");

        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> createExhibition();
            case 2 -> showAllExhibitions();
            case 3 -> findExhibitionById();
            case 4 -> updateExhibition();
            case 5 -> deleteExhibition();
            case 0 -> start();
            default -> {
                System.out.println("Неверный выбор!");
                manageExhibitions();
            }
        }
        manageExhibitions();
    }

    private void createExhibition(){
        System.out.println("\nСОЗДАНИЕ НОВОЙ ВЫСТАВКИ");
        System.out.print("Введите ID выставки: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();

        if(exhibitionController.getById(id) != null){
            System.out.println("Выставка с таким id уже есть!");
            return;
        }

        System.out.print("Введите название выставки: ");
        String name = scanner.nextLine();

        System.out.print("Введите дату начала (гггг-мм-дд): ");
        String startDateStr = scanner.nextLine();
        Date startDate;
        try {
            startDate = java.sql.Date.valueOf(startDateStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный формат даты. Используйте формат: гггг-мм-дд");
            return;
        }

        System.out.print("Введите дату окончания (гггг-мм-дд): ");
        String endDateStr = scanner.nextLine();
        Date endDate;
        try {
            endDate = java.sql.Date.valueOf(endDateStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный формат даты. Используйте формат: гггг-мм-дд");
            return;
        }

        System.out.print("Введите страну: ");
        String country = scanner.nextLine();

        System.out.print("Введите город: ");
        String city = scanner.nextLine();

        System.out.print("Введите место проведения: ");
        String venue = scanner.nextLine();

        System.out.print("Введите ответственного: ");
        String responsible = scanner.nextLine();

        Exhibition exhibition = new Exhibition(id, name, startDate, endDate, country, city, venue, responsible);
        try {
            exhibitionController.create(exhibition);
            Exhibition created = exhibitionController.getById(id);
            System.out.println("Создано: " + created);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showAllExhibitions(){
        System.out.println("\nВСЕ ВЫСТАВКИ");
        ArrayList<Exhibition> exhibitions = exhibitionController.getAll();
        if (exhibitions.isEmpty()) {
            System.out.println("Выставки не найдены");
        } else {
            for (Exhibition exhibition: exhibitions){
                System.out.println(exhibition);
            }
        }
    }

    private void findExhibitionById(){
        System.out.print("Введите ID выставки: ");
        int id = scanner.nextInt();
        Exhibition exhibition = exhibitionController.getById(id);
        if (exhibition != null) {
            System.out.println(exhibition);
        } else {
            System.out.println("Выставка не найдена");
        }
    }

    private void updateExhibition(){
        System.out.print("Введите ID выставки для обновления: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if(exhibitionController.getById(id)==null){
            System.out.println("Такой выставки нет");
            return;
        }

        System.out.print("Новое название выставки: ");
        String name = scanner.nextLine();

        System.out.print("Новая дата начала (гггг-мм-дд): ");
        String startDateStr = scanner.nextLine();
        Date startDate;
        try {
            startDate = java.sql.Date.valueOf(startDateStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный формат даты. Используйте формат: гггг-мм-дд");
            return;
        }

        System.out.print("Новая дата окончания (гггг-мм-дд): ");
        String endDateStr = scanner.nextLine();
        Date endDate;
        try {
            endDate = java.sql.Date.valueOf(endDateStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный формат даты. Используйте формат: гггг-мм-дд");
            return;
        }

        System.out.print("Новая страна: ");
        String country = scanner.nextLine();

        System.out.print("Новый город: ");
        String city = scanner.nextLine();

        System.out.print("Новое место проведения: ");
        String venue = scanner.nextLine();

        System.out.print("Новый ответственный: ");
        String responsible = scanner.nextLine();

        Exhibition exhibition = new Exhibition(id, name, startDate, endDate, country, city, venue, responsible);
        try {
            exhibitionController.update(exhibition);
            System.out.println("Выставка успешно обновлена");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteExhibition() {
        System.out.print("Введите ID выставки для удаления: ");
        int id = scanner.nextInt();

        Exhibition exhibition = exhibitionController.getById(id);
        if (exhibition != null) {
            try {
                exhibitionController.delete(id);
                System.out.println("Выставка с ID " + id + " удалена успешно");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Выставка с ID " + id + " не найдена");
        }
    }

    // === УПРАВЛЕНИЕ ЭКСПОНАТАМИ ===
    private void manageExhibits() {
        System.out.println("\n=== УПРАВЛЕНИЕ ЭКСПОНАТАМИ ===");
        System.out.println("1. Создать экспонат");
        System.out.println("2. Показать все экспонаты");
        System.out.println("3. Найти экспонат по ID");
        System.out.println("4. Обновить экспонат");
        System.out.println("5. Удалить экспонат");
        System.out.println("0. Назад");
        System.out.print("Выберите действие: ");

        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> createExhibit();
            case 2 -> showAllExhibits();
            case 3 -> findExhibitById();
            case 4 -> updateExhibit();
            case 5 -> deleteExhibit();
            case 0 -> start();
            default -> {
                System.out.println("Неверный выбор!");
                manageExhibits();
            }
        }
        manageExhibits();
    }

    private void createExhibit(){
        System.out.println("\nСОЗДАНИЕ НОВОГО ЭКСПОНАТА");
        System.out.print("Введите ID экспоната: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();

        if(exhibitController.getById(id) != null){
            System.out.println("Экспонат с таким id уже есть!");
            return;
        }

        System.out.print("Введите название экспоната: ");
        String name = scanner.nextLine();

        System.out.print("Введите описание экспоната: ");
        String description = scanner.nextLine();

        System.out.print("Введите период создания: ");
        String creationPeriod = scanner.nextLine();

        System.out.print("Введите автора: ");
        String author = scanner.nextLine();

        System.out.print("Введите ID зала: ");
        Integer hallId = scanner.nextInt();
        scanner.nextLine();

        Exhibit exhibit = new Exhibit(id, name, description, creationPeriod, author, hallId);
        try {
            exhibitController.create(exhibit);
            Exhibit created = exhibitController.getById(id);
            System.out.println("Создано: " + created);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showAllExhibits(){
        System.out.println("\nВСЕ ЭКСПОНАТЫ");
        ArrayList<Exhibit> exhibits = exhibitController.getAll();
        if (exhibits.isEmpty()) {
            System.out.println("Экспонаты не найдены");
        } else {
            for (Exhibit exhibit: exhibits){
                System.out.println(exhibit);
            }
        }
    }

    private void findExhibitById(){
        System.out.print("Введите ID экспоната: ");
        int id = scanner.nextInt();
        Exhibit exhibit = exhibitController.getById(id);
        if (exhibit != null) {
            System.out.println(exhibit);
        } else {
            System.out.println("Экспонат не найден");
        }
    }

    private void updateExhibit(){
        System.out.print("Введите ID экспоната для обновления: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if(exhibitController.getById(id)==null){
            System.out.println("Такого экспоната нет");
            return;
        }

        System.out.print("Новое название экспоната: ");
        String name = scanner.nextLine();

        System.out.print("Новое описание экспоната: ");
        String description = scanner.nextLine();

        System.out.print("Новый период создания: ");
        String creationPeriod = scanner.nextLine();

        System.out.print("Новый автор: ");
        String author = scanner.nextLine();

        System.out.print("Новый ID зала: ");
        Integer hallId = scanner.nextInt();
        scanner.nextLine();

        Exhibit exhibit = new Exhibit(id, name, description, creationPeriod, author, hallId);
        try {
            exhibitController.update(exhibit);
            System.out.println("Экспонат успешно обновлен");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteExhibit() {
        System.out.print("Введите ID экспоната для удаления: ");
        int id = scanner.nextInt();

        Exhibit exhibit = exhibitController.getById(id);
        if (exhibit != null) {
            try {
                exhibitController.delete(id);
                System.out.println("Экспонат с ID " + id + " удален успешно");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Экспонат с ID " + id + " не найден");
        }
    }

    // === УПРАВЛЕНИЕ УЧАСТИЕМ В ВЫСТАВКАХ ===
    private void manageParticipations() {
        System.out.println("\n=== УПРАВЛЕНИЕ УЧАСТИЕМ ЭКСПОНАТОВ В ВЫСТАВКАХ ===");
        System.out.println("1. Добавить участие");
        System.out.println("2. Показать все участия");
        System.out.println("3. Найти участие по ID");
        System.out.println("4. Обновить участие");
        System.out.println("5. Удалить участие");
        System.out.println("0. Назад");
        System.out.print("Выберите действие: ");

        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> createParticipation();
            case 2 -> showAllParticipations();
            case 3 -> findParticipationById();
            case 4 -> updateParticipation();
            case 5 -> deleteParticipation();
            case 0 -> start();
            default -> {
                System.out.println("Неверный выбор!");
                manageParticipations();
            }
        }
        manageParticipations();
    }

    private void createParticipation(){
        System.out.println("\nДОБАВЛЕНИЕ УЧАСТИЯ ЭКСПОНАТА В ВЫСТАВКЕ");
        System.out.print("Введите ID участия: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();

        if(participationController.getById(id) != null){
            System.out.println("Участие с таким id уже есть!");
            return;
        }

        System.out.print("Введите ID экспоната: ");
        Integer exhibitId = scanner.nextInt();

        System.out.print("Введите ID выставки: ");
        Integer exhibitionId = scanner.nextInt();
        scanner.nextLine();

        ExhibitParticipation participation = new ExhibitParticipation(id, exhibitId, exhibitionId);
        try {
            participationController.create(participation);
            ExhibitParticipation created = participationController.getById(id);
            System.out.println("Создано: " + created);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showAllParticipations(){
        System.out.println("\nВСЕ УЧАСТИЯ");
        ArrayList<ExhibitParticipation> participations = participationController.getAll();
        if (participations.isEmpty()) {
            System.out.println("Участия не найдены");
        } else {
            for (ExhibitParticipation participation: participations){
                System.out.println(participation);
            }
        }
    }

    private void findParticipationById(){
        System.out.print("Введите ID участия: ");
        int id = scanner.nextInt();
        ExhibitParticipation participation = participationController.getById(id);
        if (participation != null) {
            System.out.println(participation);
        } else {
            System.out.println("Участие не найдено");
        }
    }

    private void updateParticipation(){
        System.out.print("Введите ID участия для обновления: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if(participationController.getById(id)==null){
            System.out.println("Такого участия нет");
            return;
        }

        System.out.print("Новый ID экспоната: ");
        Integer exhibitId = scanner.nextInt();

        System.out.print("Новый ID выставки: ");
        Integer exhibitionId = scanner.nextInt();
        scanner.nextLine();

        ExhibitParticipation participation = new ExhibitParticipation(id, exhibitId, exhibitionId);
        try {
            participationController.update(participation);
            System.out.println("Участие успешно обновлено");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteParticipation() {
        System.out.print("Введите ID участия для удаления: ");
        int id = scanner.nextInt();

        ExhibitParticipation participation = participationController.getById(id);
        if (participation != null) {
            try {
                participationController.delete(id);
                System.out.println("Участие с ID " + id + " удалено успешно");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Участие с ID " + id + " не найдено");
        }
    }
}