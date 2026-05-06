package uk.ac.soton.comp1206;

import javafx.scene.control.Button;
import javafx.scene.text.Font;

public class GameBoard {
    private int size;
    private String[][] board;
    private Button[][] buttons;
    private String currentPlayer;

    public GameBoard(int size) {
        this.size = size;
        this.board = new String[size][size];
        this.buttons = new Button[size][size];
        currentPlayer = "X";

        initializeBoard();
        initializeButtons();
    }

    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = "";
            }
        }
    }

    private void initializeButtons() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Button button = new Button();
                button.setText(board[i][j]);
                button.setFont(new Font(50));
                button.setPrefSize(300, 300);

                int finalI = i;
                int finalJ = j;
                button.setOnAction(e -> {
                    makeMove(finalI, finalJ);
                    button.setText(board[finalI][finalJ]);

                    NoughtsAndCrosses.updateTurnLabel();

                    // Winner
                    if (!checkWinner().equals("")){
                        NoughtsAndCrosses.winBox.setVisible(true);
                        NoughtsAndCrosses.updateWinnerLabel(checkWinner());
                        setAllButtonsDisable(true);
                        return;
                    }

                    // Draw
                    if (checkBoardFull()) {
                        NoughtsAndCrosses.winBox.setVisible(true);
                        NoughtsAndCrosses.updateWinnerLabel("");
                        setAllButtonsDisable(true);
                        return;
                    }
                });
                buttons[i][j] = button;
            }
        }
    }

    public void resetBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = "";
                buttons[i][j].setText("");
            }
        }
        currentPlayer = "X";
        setAllButtonsDisable(false);
    }

    private void switchPlayer(){
        if (currentPlayer.equals("X")){
            currentPlayer = "O";
        } else {
            currentPlayer = "X";
        }
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public void makeMove(int row, int col) {
        if (!board[row][col].isEmpty()){
            return;
        }

        board[row][col] = currentPlayer;
        switchPlayer();
    }

    public Button getButton(int row, int col) {
        return buttons[row][col];
    }

    public String checkWinner() {
        // Check columns
        String checkColumns = checkColumns();
        if (!checkColumns.equals("")) return checkColumns;

        // Check rows
        String checkRows = checkRows();
        if (!checkRows.equals("")) return checkRows;

        // Check main diagonal ( \ )
        String checkMainDiagonal = checkMainDiagonal();
        if (!checkMainDiagonal.equals("")) return checkMainDiagonal;

        // Check anti diagonal ( / )
        String checkAntiDiagonal = checkAntiDiagonal();
        if (!checkAntiDiagonal.equals("")) return checkAntiDiagonal;

        return "";
    }

    private String checkColumns() {
        for (int col = 0; col < size; col++) {
            String player = board[col][0];
            if (player.equals("")) continue;

            for (int row = 0; row < size; row++) {
                if (!board[col][row].equals(player)) {
                    break;
                }

                if (row == size - 1) {
                    // Passed through column with no breaks
                    return player;
                }
            }
        }
        return "";
    }

    private String checkRows() {
        for (int row = 0; row < size; row++) {
            String player = board[0][row];
            if (player.equals("")) continue;

            for (int col = 0; col < size; col++) {
                if (!board[col][row].equals(player)) {
                    break;
                }

                if (col == size - 1) {
                    // Passed through row with no breaks
                    return player;
                }
            }
        }
        return "";
    }

    private String checkMainDiagonal() {
        String player = board[0][0];
        if (player.equals("")) return "";

        for (int i = 0; i < size; i++) {
            if (!board[i][i].equals(player)) {
                return "";
            }
        }

        return player;
    }

    private String checkAntiDiagonal() {
        String player = board[0][size-1];
        if (player.equals("")) return "";

        for (int i = 0; i < size; i++) {
            if (!board[i][size-i-1].equals(player)) {
                return "";
            }
        }

        return player;
    }

    private boolean checkBoardFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j].equals("")) {
                    return false;
                }
            }
        }
        return true;
    }

    private void setAllButtonsDisable(boolean value){
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                buttons[i][j].setDisable(value);
            }
        }
    }

}
