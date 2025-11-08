package m9.hm.fasad;

public class Main {
    public static void main(String[] args) {
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole gameConsole = new GameConsole();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audio, dvd, gameConsole);

        homeTheater.watchMovie("Интерстеллар");
        homeTheater.setVolume(30);
        homeTheater.endMovie();

        homeTheater.playGame("Super Fast Racer 3000");
        homeTheater.turnOffAll();

        homeTheater.listenToMusic("Bluetooth");
        homeTheater.setVolume(12);
        homeTheater.turnOffAll();
    }
}