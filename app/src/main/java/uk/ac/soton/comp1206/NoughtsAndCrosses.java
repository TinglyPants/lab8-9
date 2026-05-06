package uk.ac.soton.comp1206;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Optional;


public class NoughtsAndCrosses extends Application {

    public static GameBoard gameBoard;
    public static VBox vbox = new VBox();
    public static Label turnLabel = new Label();
    public static Label scoresLabel = new Label();
    public static GridPane grid = new GridPane();
    public static HBox winBox = new HBox();
    public static Label winnerLabel = new Label();
    public static Button resetButton = new Button();

    public static int XWins = 0;
    public static int OWins = 0;
    public static int Draws = 0;

    public static int size = 3;
    public static String playerXName = "Player X";
    public static String playerOName = "Player O";

    @Override
    public void start(Stage stage) {
        StartupDialog dialog = new StartupDialog();
        dialog.showAndWait();

        gameBoard = new GameBoard(size);

        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(30);
        vbox.getChildren().add(turnLabel);
        vbox.getChildren().add(scoresLabel);
        vbox.getChildren().add(grid);
        vbox.getChildren().add(winBox);

        winBox.setAlignment(Pos.CENTER);
        winBox.setSpacing(30);
        winBox.getChildren().add(winnerLabel);
        winBox.getChildren().add(resetButton);
        winBox.setVisible(false);

        turnLabel.setPrefHeight(60);
        turnLabel.setFont(new Font(40));

        scoresLabel.setPrefHeight(60);
        scoresLabel.setFont(new Font(40));
        updateScoresLabel();

        winnerLabel.setText("WINNER LABEL");
        winnerLabel.setPrefHeight(60);
        winnerLabel.setFont(new Font(40));

        resetButton.setText("RESET");
        resetButton.setFont(new Font(40));
        resetButton.setPrefHeight(60);
        resetButton.setOnAction(e -> {
            String winner = gameBoard.checkWinner();

            if (winner.equals("X")) {
                XWins++;
            } else if (winner.equals("O")) {
                OWins++;
            } else {
                Draws++;
            }
            updateScoresLabel();
            winBox.setVisible(false);

            gameBoard.resetBoard();
            updateTurnLabel();
        });

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid.add(gameBoard.getButton(i, j), i, j);
            }
        }

        stage.setScene(new Scene(vbox, 900, 1200));

        stage.setTitle("Noughts and Crosses");
        stage.show();
    }

    private void updateScoresLabel() {
        scoresLabel.setText(playerXName + "'s Wins: " + XWins + ", " + playerOName + "'s Wins: " + OWins + ", Draws: " + Draws);
    }

    public static void updateWinnerLabel(String winner) {
        if (winner.equals("")) {
            winnerLabel.setText("Nobody wins! Yay!");
        } else {
            winnerLabel.setText(XorOToName(winner) + " Wins!");
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText(winnerLabel.getText());

        alert.showAndWait();
    }

    private static String XorOToName(String player) {
        if (player.equals("X")) {
            return playerXName;
        } else {
            return playerOName;
        }
    }

    public static void updateTurnLabel() {
        turnLabel.setText(XorOToName(gameBoard.getCurrentPlayer()) + "'s turn!");
    }

    public static void main(String[] args) {
        launch();
    }

}