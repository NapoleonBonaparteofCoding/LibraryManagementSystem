
package library.app;

import library.model.Book;
import library.model.Magazine;
import library.model.Member;
import library.service.LibraryService;
import library.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        LibraryService libraryService = new LibraryService();

        loadSampleData(libraryService);

        ConsoleUI consoleUI = new ConsoleUI(libraryService);

        consoleUI.run();
    }


    private static void loadSampleData(LibraryService service) {


        service.addItem(new Book(
            "B001",
            "Rat i mir",
            2008,
            "Lav Tolstoj",
            "978-0132350884"
        ));

        service.addItem(new Book(
            "B002",
            "Kockar",
            2018,
            "Fjodor Dostojevski",
            "978-0134685991"
        ));


        service.addItem(new Magazine(
            "M001",
            "Tempo",
            2024,
            "Politika",
            1
        ));

        service.addItem(new Magazine(
            "M002",
            "National geography",
            2023,
            "Neki Ameri",
            5
        ));


        service.addMember(new Member(
            "U001",
            "Marko",
            "Jack",
            "marko.jack@example.com",
            "+381606464646"
        ));

        service.addMember(new Member(
            "U002",
            "Lara",
            "Croft",
            "lara.croft@ex0ample.com",
            "+381678696690"
        ));
    }
}
