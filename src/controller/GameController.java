package controller;

import exceptions.BotCountException;
import exceptions.PlayerCountDimensionMismatchException;
import exceptions.SymbolCountException;
import model.Game;
import model.GameState;
import model.Player;
import strategies.winningStrategies.WinningStrategy;

import java.util.List;

public class GameController {
    public Game startGame(int dimension,
                          List<Player> Players,
                          List<WinningStrategy> winningStrategies) throws BotCountException, SymbolCountException,
            PlayerCountDimensionMismatchException {

        // create the game
        // validate before creating the game
        return Game.getBuilder()
                .setDimension(dimension)
                .setPlayers(Players)
                .setWinningStrategies(winningStrategies)
                .build();
    }

    public void makeMove(Game game) {

    }

    public void displayBoard(Game game){

    }

    public Player getWinner(Game game){
        return game.getWinner();
    }

    public GameState checkGameState(Game game){
        return game.getGameState();
    }

    public void undo(Game game){

    }


}
