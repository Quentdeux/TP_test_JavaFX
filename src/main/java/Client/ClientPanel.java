package Client;
import Common.Message;
import javafx.application.Platform;
import javafx.event.*;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.text.TextFlow;

public class ClientPanel extends Parent {
    TextArea textToSend;
    ScrollPane scrollReceivedText;
    TextFlow receivedText;
    Button sendBtn;
    Button clearBtn;

    public ClientPanel() {
        // Instanciation des éléments
        textToSend = new TextArea();
        scrollReceivedText = new ScrollPane();
        receivedText = new TextFlow();
        sendBtn = new Button();
        clearBtn = new Button();

        // Affichage des éléments en ayant besoin
        receivedText.setVisible(true);
        sendBtn.setVisible(true);
        clearBtn.setVisible(true);

        // Position et encapsulation des éléments
        scrollReceivedText.setLayoutX(100);
        scrollReceivedText.setLayoutY(25);
        scrollReceivedText.setPrefWidth(400);
        scrollReceivedText.setPrefHeight(300);
        scrollReceivedText.setContent(receivedText);
        scrollReceivedText.vvalueProperty().bind(receivedText.heightProperty());

        textToSend.setPrefWidth(325);
        textToSend.setPrefHeight(125);
        textToSend.setLayoutX(100);
        textToSend.setLayoutY(350);

        sendBtn.setText("Send");
        sendBtn.setPrefHeight(25);
        sendBtn.setPrefWidth(50);
        sendBtn.setLayoutX(450);
        sendBtn.setLayoutY(375);

        clearBtn.setText("Clear");
        clearBtn.setPrefHeight(25);
        clearBtn.setPrefWidth(50);
        clearBtn.setLayoutX(450);
        clearBtn.setLayoutY(425);

        // Ajout des interactions

        sendBtn.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent actionEvent) {
            Message message = new Message("Client", textToSend.getText());
            printNewMessage(message);
            textToSend.setText("");
        }
        });

        clearBtn.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            textToSend.setText("");
            }
        });

        // Ajout du contenu à l'interface
        this.getChildren().add(scrollReceivedText);
        this.getChildren().add(textToSend);
        this.getChildren().add(clearBtn);
        this.getChildren().add(sendBtn);
    }

    public void printNewMessage(Message mess) {
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                Label text = new Label("\n" + mess.toString());
                text.setPrefWidth(receivedText.getPrefWidth() - 20);
                text.setAlignment(Pos.CENTER_LEFT);
                receivedText.getChildren().add(text);
            }
        });
    }
}
