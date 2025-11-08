package m9.hm.fasad;

public class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole gameConsole;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole gameConsole) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.gameConsole = gameConsole;
    }

    public void watchMovie(String movie) {
        System.out.println("\n--- Подготовка к просмотру фильма ---");
        tv.on();
        audio.on();
        dvd.on();

        dvd.insertDisc(movie);
        dvd.play();

        audio.setInput("DVD");
        audio.setVolume(25);
        tv.setChannel(1);
        tv.setAudioInput("AudioSystem");
        System.out.println("--- Система готова к просмотру фильма ---\n");
    }

    public void endMovie() {
        System.out.println("\n--- Завершение просмотра фильма ---");
        dvd.stop();
        dvd.off();
        audio.off();
        tv.off();
        System.out.println("--- Все устройства выключены ---\n");
    }

    public void playGame(String game) {
        System.out.println("\n--- Подготовка к игре ---");
        tv.on();
        gameConsole.on();
        audio.on();

        gameConsole.startGame(game);
        audio.setInput("GameConsole");
        audio.setVolume(18);
        tv.setChannel(99); // условный канал для консоли
        System.out.println("--- Готово: можно играть ---\n");
    }

    public void listenToMusic(String source) {
        System.out.println("\n--- Подготовка к прослушиванию музыки ---");
        tv.on();
        audio.on();

        tv.setAudioInput("AudioSystem");
        audio.setInput(source);
        audio.setVolume(15);
        System.out.println("--- Готово: можно слушать музыку ---\n");
    }

    public void setVolume(int level) {
        System.out.println("\n--- Регулировка громкости через фасад ---");
        audio.on(); // если нужно, включаем аудиосистему
        audio.setVolume(level);
        System.out.println("--- Громкость изменена ---\n");
    }

    public void turnOffAll() {
        System.out.println("\n--- Полное выключение системы ---");
        dvd.stop();
        dvd.off();
        gameConsole.off();
        audio.off();
        tv.off();
        System.out.println("--- Все устройства выключены ---\n");
    }
}