package m9.hm.fasad;

public class TV {
    private boolean isOn = false;
    private int channel = 1;
    private String audioInput = "Internal";

    public void on() {
        if (!isOn) {
            isOn = true;
            System.out.println("TV: Включен");
        } else {
            System.out.println("TV: Уже включён");
        }
    }

    public void off() {
        if (isOn) {
            isOn = false;
            System.out.println("TV: Выключен");
        } else {
            System.out.println("TV: Уже выключен");
        }
    }

    public void setChannel(int channel) {
        if (!isOn) {
            System.out.println("TV: Нельзя сменить канал. TV выключен.");
            return;
        }
        this.channel = channel;
        System.out.println("TV: Установлен канал " + channel);
    }

    public int getChannel() {
        return channel;
    }

    public void setAudioInput(String source) {
        if (!isOn) {
            System.out.println("TV: Нельзя установить аудиовход. TV выключен.");
            return;
        }
        this.audioInput = source;
        System.out.println("TV: Аудиовход установлен на " + source);
    }

    public String getAudioInput() {
        return audioInput;
    }
}