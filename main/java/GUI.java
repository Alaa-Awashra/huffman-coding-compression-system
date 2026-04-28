// GUI.java
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

/*
    This Class to provide an action when the user clicks on the compress or decompress buttons, it opens a dialog to
    select a file and return it to the compress or decompress class to start the process.
* */
public class GUI {
    public GUI() {

    }

    // Main screen (background + buttons)
    public static void showMain(Stage stage) {
        // Image for background
        Image background = new Image("file:background1.png");

        // BackgroundImage to set the background image on root pane
        BackgroundImage backgroundImage = new BackgroundImage(background,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                null,
                new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, true, true, true, true));

        // Buttons
        Button btCompress = new Button("Compress");
        btCompress.setPrefSize(125, 75);

        Button btDecompress = new Button("Decompress");
        btDecompress.setPrefSize(125, 75);

        HBox hbCompression = new HBox(10);
        hbCompression.getChildren().addAll(btCompress, btDecompress);
        hbCompression.setAlignment(Pos.CENTER);
        hbCompression.setPadding(new Insets(0, 70, 250, 0));

        BorderPane root = new BorderPane();
        root.setBackground(new Background(backgroundImage));
        root.setBottom(hbCompression);
        BorderPane.setAlignment(hbCompression, Pos.CENTER);

        Scene scene = new Scene(root);

        File cssFile = new File("style.css");
        if (cssFile.exists()) {
            scene.getStylesheets().add(cssFile.toURI().toString());
        } else {
            System.out.println("CSS not found at: " + cssFile.getAbsolutePath());
        }

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.setTitle("Huffman Coding");
        stage.show();

        btCompress.setOnAction(e -> {
            GUI.compress(stage, scene);
        });

        btDecompress.setOnAction(e -> {
            GUI.decompress(stage, scene);
        });
    }

    /*
        This function opens a filechooser to choose a file to compress and return it to the Compress class. It first
        checks if the file is valid, any file is valid except the .huff files. If the user chose invalid file, it will
        open an alert to the user
     */
    public static void compress(Stage stage, Scene scene) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a file to compress");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("All Files", "*.*"));
        File file = fileChooser.showOpenDialog(stage);
        if (file == null || file.getName().endsWith(".huff")) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid File Selection");
            alert.setContentText("Select a valid file to compress");
            alert.showAndWait();
        } else {
            Compress compress = new Compress(scene, file);
        }
    }

    /*
        This function opens a filechooser to choose a file to decompress and return it to the Decompress class. It first
        checks if the file is valid, only .huff files are valid. If the user chose invalid file, it will open an alert to
        the user
    */
    public static void decompress(Stage stage, Scene scene) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a file to decompress");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Huffman Files", "*.huff"));
        File file = fileChooser.showOpenDialog(stage);
        if (file == null || !file.getName().endsWith(".huff")) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid File Selection");
            alert.setContentText("Select a valid file to decompress");
            alert.showAndWait();
        } else {
            Decompress decompress = new Decompress(scene, file);
        }
    }
}
