import controllers.ExhibitController;
import controllers.ExhibitParticipationController;
import controllers.ExhibitionController;
import controllers.HallController;
import models.*;
import repositories.jdbc.*;
import services.*;

public class Main {
    public static void main() {
        // Используем JDBC репозитории вместо работы с памятью
        HallRepositoryJDBC hallRepository = new HallRepositoryJDBC();
        ExhibitionRepositoryJDBC exhibitionRepository = new ExhibitionRepositoryJDBC();
        ExhibitRepositoryJDBC exhibitRepository = new ExhibitRepositoryJDBC();
        ExhibitParticipationRepositoryJDBC participationRepository = new ExhibitParticipationRepositoryJDBC();

        HallService hallService = new HallService(hallRepository);
        ExhibitionService exhibitionService = new ExhibitionService(exhibitionRepository);
        ExhibitService exhibitService = new ExhibitService(exhibitRepository);
        ExhibitParticipationService participationService = new ExhibitParticipationService(participationRepository);

        HallController hallController = new HallController(hallService);
        ExhibitionController exhibitionController = new ExhibitionController(exhibitionService);
        ExhibitController exhibitController = new ExhibitController(exhibitService);
        ExhibitParticipationController participationController = new ExhibitParticipationController(participationService);

        for(Hall hall: hallController.getAll()){
            System.out.println(hall);
        }
        System.out.println();
        for (Exhibit exhibit: exhibitController.getAll()){
            System.out.println(exhibit);
        }
        System.out.println();
        for (Exhibition exhibition: exhibitionController.getAll()){
            System.out.println(exhibition);
        }
        System.out.println();
        for(ExhibitParticipation exhibitParticipation: participationController.getAll()){
            System.out.println(exhibitParticipation);
        }


        Console console = new Console(hallController, exhibitionController, exhibitController, participationController);
        console.start();
    }
}
