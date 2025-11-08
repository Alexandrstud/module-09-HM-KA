package m9.hm.fasad;

public class DVDPlayer {
    private boolean isOn = false;
    private String currentDisc = null;
    private boolean isPlaying = false;

    public void on() {
        if (!isOn) {
            isOn = true;
            System.out.println("DVDPlayer: Включен");
        } else {
            System.out.println("DVDPlayer: Уже включен");
        }
    }

    public void off() {
        if (isOn) {
            stop();
            isOn = false;
            System.out.println("DVDPlayer: Выключен");
        } else {
            System.out.println("DVDPlayer: Уже выключен");
        }
    }

    public void insertDisc(String discTitle) {
        currentDisc = discTitle;
        System.out.println("DVDPlayer: Диск '" + discTitle + "' вставлен");
    }

    public void play() {
        if (!isOn) {
            System.out.println("DVDPlayer: Нельзя проигрывать. Устройство выключено.");
            return;
        }
        if (currentDisc == null) {
            System.out.println("DVDPlayer: Нет диска для воспроизведения.");
            return;
        }
        isPlaying = true;
        System.out.println("DVDPlayer: Воспроизведение '" + currentDisc + "'");
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println("DVDPlayer: Пауза");
        } else {
            System.out.println("DVDPlayer: Не проигрывается");
        }
    }

    public void stop() {
        if (isPlaying || currentDisc != null) {
            isPlaying = false;
            System.out.println("DVDPlayer: Остановлено");
        }
    }

    public String getCurrentDisc() {
        return currentDisc;
    }
}