package uk.ac.soton.comp1206;

import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class StartupDialog extends Dialog<Void> {

    private ButtonType okButton;
    private Button okButtonNode;

    private VBox vBox = new VBox();
    private HBox gridSizeHBox = new HBox();
    private HBox playerXNameHBox = new HBox();
    private HBox playerONameHBox = new HBox();

    private Label gridSizeLabel = new Label();
    private TextField gridSizeTextField = new TextField();

    private Label playerXNameLabel = new Label();
    private TextField playerXNameTextField = new TextField();

    private Label playerONameLabel = new Label();
    private TextField playerONameTextField = new TextField();

    public StartupDialog() {
        super();
        setTitle("Startup");
        setHeaderText("Please enter the following");

        okButton = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().add(okButton);
        okButtonNode = (Button) getDialogPane().lookupButton(okButton);
        okButtonNode.setDisable(true);

        vBox.getChildren().add(gridSizeHBox);
        vBox.getChildren().add(playerXNameHBox);
        vBox.getChildren().add(playerONameHBox);

        gridSizeLabel.setText("Enter grid size: ");
        gridSizeTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            tryEnableOKButton();
            try {
                NoughtsAndCrosses.size = Integer.parseInt(newValue);
                if (NoughtsAndCrosses.size < 3 || NoughtsAndCrosses.size > 10){
                    NoughtsAndCrosses.size = 3;
                }
            } catch (Exception e){
                NoughtsAndCrosses.size = 3;
            }
        });

        gridSizeHBox.getChildren().add(gridSizeLabel);
        gridSizeHBox.getChildren().add(gridSizeTextField);

        playerXNameLabel.setText("Enter Player X name: ");
        playerXNameTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            tryEnableOKButton();
            NoughtsAndCrosses.playerXName = newValue;
        });

        playerXNameHBox.getChildren().add(playerXNameLabel);
        playerXNameHBox.getChildren().add(playerXNameTextField);

        playerONameLabel.setText("Enter Player O name: ");
        playerONameTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            tryEnableOKButton();
            NoughtsAndCrosses.playerOName = newValue;
        });

        playerONameHBox.getChildren().add(playerONameLabel);
        playerONameHBox.getChildren().add(playerONameTextField);


        getDialogPane().setContent(vBox);
    }

    private void tryEnableOKButton() {
        if (gridSizeTextField.textProperty().isEmpty().get()){
            okButtonNode.setDisable(true);
            return;
        }

        if (playerXNameTextField.textProperty().isEmpty().get()){
            okButtonNode.setDisable(true);
            return;
        }

        if (playerONameTextField.textProperty().isEmpty().get()){
            okButtonNode.setDisable(true);
            return;
        }

        okButtonNode.setDisable(false);
    }
}
