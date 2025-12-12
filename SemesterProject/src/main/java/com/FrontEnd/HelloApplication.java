package com.FrontEnd;

import com.BackEnd.MediaController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.Collections;
import java.util.Objects;

public class HelloApplication extends Application {

    private MediaController mediaPlayer;
    private MediaPlayer fxPlayer;

    private Label statusLabel;
    private Slider volumeSlider;

    @Override
    public void start(Stage stage) {

        mediaPlayer = new MediaController(null, 50);

        statusLabel = new Label("Aura Audio Player");
        statusLabel.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

        Button playButton = new Button("Play");
        Button pauseButton = new Button("Pause");
        Button stopButton = new Button("Stop");
        Button removeSongButton = new Button("Remove");
        Button nextButton = new Button("Next");
        Button prevButton = new Button("Previous");
        Button shuffleButton = new Button("Shuffle");
        Button totalButton = new Button("Total");
        Button saveButton = new Button("Save");
        Button loadButton = new Button("Load");
        Button chooseButton = new Button("Choose File");

        String btnStyle = "-fx-background-color: #333333; -fx-text-fill: white;";
        for (Button b : new Button[]{playButton, pauseButton, stopButton, removeSongButton, nextButton, prevButton,
                shuffleButton, totalButton, saveButton, loadButton, chooseButton}) {
            b.setStyle(btnStyle);
        }

        volumeSlider = new Slider(0, 100, 50);
        volumeSlider.setPrefWidth(200);
        volumeSlider.setShowTickMarks(true);
        volumeSlider.setShowTickLabels(true);

        Label volumeLabel = new Label("50%");
        volumeLabel.setStyle("-fx-text-fill: white;");

        HBox volumeBox = new HBox(10, new Label("Volume:"), volumeSlider, volumeLabel);
        volumeBox.setAlignment(Pos.CENTER_LEFT);
        volumeBox.setPadding(new Insets(8));
        ((Label) volumeBox.getChildren().get(0)).setStyle("-fx-text-fill: white;");

        HBox buttonBox = new HBox(10, playButton, pauseButton, stopButton, removeSongButton,
                nextButton, prevButton, shuffleButton, totalButton, saveButton, loadButton, chooseButton);
        buttonBox.setPadding(new Insets(10));

        VBox bottomBox = new VBox(10, buttonBox, volumeBox);
        VBox topBox = new VBox(10, statusLabel);
        topBox.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setBottom(bottomBox);
        root.setStyle("-fx-background-color: black;");

        ImageView albumArtView = new ImageView();
        albumArtView.setPreserveRatio(true);
        Image albumArt = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/batman.jpg")));
        albumArtView.setImage(albumArt);
        albumArtView.fitWidthProperty().bind(root.widthProperty().subtract(20));
        albumArtView.fitHeightProperty().bind(root.heightProperty().subtract(150));
        root.setCenter(albumArtView);


        playButton.setOnAction(e -> playCurrentAudio());
        pauseButton.setOnAction(e -> {
            if (fxPlayer != null) fxPlayer.pause();
            statusLabel.setText("Paused");
        });
        stopButton.setOnAction(e -> {
            if (fxPlayer != null) fxPlayer.stop();
            statusLabel.setText("Stopped");
        });

        chooseButton.setOnAction(e -> chooseFile(stage));
        removeSongButton.setOnAction(e -> removeCurrentSong());
        nextButton.setOnAction(e -> playNext());
        prevButton.setOnAction(e -> playPrevious());
        shuffleButton.setOnAction(e -> shufflePlaylist());
        totalButton.setOnAction(e -> statusLabel.setText("Total Songs: " + mediaPlayer.getPlayList().songsCount()));
        saveButton.setOnAction(e -> savePlaylist(stage));
        loadButton.setOnAction(e -> loadPlaylist(stage));

        volumeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (fxPlayer != null) {
                fxPlayer.setVolume(newVal.doubleValue() / 100.0);
            }
            volumeLabel.setText(newVal.intValue() + "%");
        });
        Scene scene = new Scene(root, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Aura Audio Player");
        stage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/play.png"))));
        stage.show();
    }

    private void chooseFile(Stage stage) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Choose Audio File");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Media Files", "*.mp3", "*.wav", "*.m4a", "*.mp4", "*.mkv"));

        File file = fc.showOpenDialog(stage);
        if (file != null) {
            mediaPlayer.addToPlaylist(file.getAbsolutePath());
            if (mediaPlayer.getPlayList().songsCount() == 1) {
                playCurrentAudio(); // auto-play first song
            }
        }
    }

    private void removeCurrentSong() {
        int currentIndex = mediaPlayer.getPlayList().currentIndex;
        mediaPlayer.removeFromPlaylist(currentIndex);
        statusLabel.setText("Song removed.");
        playCurrentAudio();
    }

    private void playNext() {
        String next = mediaPlayer.setNextSong();
        if (next != null) playCurrentAudio(next);
    }

    private void playPrevious() {
        String prev = mediaPlayer.setPreviousSong();
        if (prev != null) playCurrentAudio(prev);
    }

    private void shufflePlaylist() {
        mediaPlayer.shuffle();
        String current = mediaPlayer.setCurrentSong();
        if (current != null) playCurrentAudio(current);
        statusLabel.setText("Playlist shuffled");
    }

    private void savePlaylist(Stage stage) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save Playlist");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fc.showSaveDialog(stage);

        if (file != null) {
            try (PrintWriter pw = new PrintWriter(file)) {
                for (String s : mediaPlayer.getPlayList().getPlayLists()) {
                    if (s != null) pw.println(s);
                }
                statusLabel.setText("Playlist saved");
            } catch (Exception e) {
                statusLabel.setText("Failed to save playlist: " + e.getMessage());
            }
        }
    }

    private void loadPlaylist(Stage stage) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Open Playlist");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fc.showOpenDialog(stage);

        if (file != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {

                mediaPlayer.getPlayList().setPlayLists(new String[50]);
                mediaPlayer.getPlayList().count = 0;
                mediaPlayer.getPlayList().currentIndex = 0;

                String line;
                while ((line = br.readLine()) != null) {
                    mediaPlayer.addToPlaylist(line);
                }


                if (mediaPlayer.getPlayList().songsCount() > 0) {
                    playCurrentAudio();
                }

                statusLabel.setText("Loaded " + mediaPlayer.getPlayList().songsCount() + " songs");
            } catch (Exception e) {
                statusLabel.setText("Failed to load playlist: " + e.getMessage());
            }
        }
    }

    private void playCurrentAudio() {
        String current = mediaPlayer.getPlayList().currentSong();
        if (current != null) playCurrentAudio(current);
    }

    private void playCurrentAudio(String path) {
        File file = new File(path);
        if (!file.exists()) return;

        if (fxPlayer != null) fxPlayer.stop();

        fxPlayer = new MediaPlayer(new Media(file.toURI().toString()));
        fxPlayer.setVolume(volumeSlider.getValue() / 100.0);

        fxPlayer.setOnReady(() -> {
            fxPlayer.play();
            statusLabel.setText("Playing: " + file.getName());
        });

        fxPlayer.setOnEndOfMedia(() -> {
            String next = mediaPlayer.setNextSong();
            if (next != null) playCurrentAudio(next);
            else statusLabel.setText("Reached end of playlist");
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
