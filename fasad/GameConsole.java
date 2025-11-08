package m9.hm.fasad;

public class GameConsole {
    private boolean isOn = false;
    private String currentGame = null;

    public void on() {
        if (!isOn) {
            isOn = true;
            System.out.println("GameConsole: Включена");
        } else {
            System.out.println("GameConsole: Уже включена");
        }
    }

    public void off() {
        if (isOn) {
            isOn = false;
            currentGame = null;
            System.out.println("GameConsole: Выключена");
        } else {
            System.out.println("GameConsole: Уже выключена");
        }
    }

    public void startGame(String game) {
        if (!isOn) {
            System.out.println("GameConsole: Нельзя запустить игру. Консоль выключена.");
            return;
        }
        currentGame = game;
        System.out.println("GameConsole: Запущена игра '" + game + "'");
    }

    public String getCurrentGame() {
        return currentGame;
    }
}