package m9.hm.fasad;

public class AudioSystem {
    private boolean isOn = false;
    private int volume = 10; // 0..100
    private String input = "Radio";

    public void on() {
        if (!isOn) {
            isOn = true;
            System.out.println("AudioSystem: Включена");
        } else {
            System.out.println("AudioSystem: Уже включена");
        }
    }

    public void off() {
        if (isOn) {
            isOn = false;
            System.out.println("AudioSystem: Выключена");
        } else {
            System.out.println("AudioSystem: Уже выключена");
        }
    }

    public void setVolume(int level) {
        if (!isOn) {
            System.out.println("AudioSystem: Нельзя изменить громкость. Система выключена.");
            return;
        }
        if (level < 0) level = 0;
        if (level > 100) level = 100;
        volume = level;
        System.out.println("AudioSystem: Громкость установлена на " + volume);
    }

    public int getVolume() {
        return volume;
    }

    public void setInput(String input) {
        if (!isOn) {
            System.out.println("AudioSystem: Нельзя установить вход. Система выключена.");
            return;
        }
        this.input = input;
        System.out.println("AudioSystem: Вход установлен на " + input);
    }

    public String getInput() {
        return input;
    }
}