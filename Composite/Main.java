package m9.hm.Composite;


public class Main {
    public static void main(String[] args) {
        Directory root = new Directory("root");

        Directory home = new Directory("home");
        Directory var = new Directory("var");
        Directory etc = new Directory("etc");

        File file1 = new File("readme.txt", 1200);
        File file2 = new File("photo.jpg", 2400000);
        File file3 = new File("log.txt", 5600);
        File file4 = new File("config.yaml", 800);

        root.addComponent(home);
        root.addComponent(var);
        root.addComponent(etc);

        home.addComponent(file1);
        home.addComponent(file2);

        var.addComponent(file3);

        etc.addComponent(file4);

        Directory userAlice = new Directory("alice");
        Directory userBob = new Directory("bob");
        home.addComponent(userAlice);
        home.addComponent(userBob);

        userAlice.addComponent(new File("document.docx", 45000));
        userAlice.addComponent(new File("music.mp3", 5000000));

        userBob.addComponent(new File("notes.txt", 300));

        File duplicate = new File("photo.jpg", 12345);
        home.addComponent(duplicate); // должна быть отклонена

        userAlice.addComponent(root);

        System.out.println("\nСтруктура файловой системы:");
        root.display();

        System.out.println("\nОбщий размер root: " + root.getSize() + " bytes");

        boolean removed = home.removeComponentByName("alice");
        System.out.println("Удаление 'alice' успешно? " + removed);

        System.out.println("\nСтруктура после удаления 'alice':");
        root.display();
        System.out.println("\nОбщий размер root: " + root.getSize() + " bytes");

        home.removeComponentByName("nonexistent.txt");
    }
}