import controller.GameController;
import model.Game;
import model.GameState;

public class Main {
    public static void main(String[] args) {
        GameController gameController = new GameController();
        System.out.println("Welcome to Tic Tac Toe!");

        Game game = new Game();
        while(gameController.checkGameState(game).equals(GameState.IN_PROGRESS)){
            gameController.displayBoard(game);
            gameController.makeMove(game);

        }

        if(gameController.checkGameState(game).equals(GameState.SUCCESS)){
            System.out.println("Winner is " + gameController.getWinner(game));
        } else if(gameController.checkGameState(game).equals(GameState.DRAW)){
            System.out.println("Draw!");
        }
    }
}
