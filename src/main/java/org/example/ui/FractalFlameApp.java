package org.example.ui;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.image.ImageUtils;
import org.example.model.FractalImage;
import org.example.render.AffineTransformation;
import org.example.render.AffineTransformationFactory;
import org.example.render.MultiThreadRenderer;
import org.example.render.Renderer;
import org.example.transformations.*;
import org.example.transformations.Transformation;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class FractalFlameApp extends Application {
    private final Spinner<Integer> widthSpinner = intSpinner(200, 4096, 1200);
    private final Spinner<Integer> heightSpinner = intSpinner(200, 4096, 800);
    private final Spinner<Integer> samplesSpinner = intSpinner(1_000, 10_000_000, 100_000);
    private final Spinner<Integer> stepsSpinner = intSpinner(10, 5_000, 1000);
    private final Spinner<Integer> threadsSpinner = intSpinner(1, 64, Runtime.getRuntime().availableProcessors());
    private final Spinner<Integer> affineCountSpinner = intSpinner(1, 100, 8);
    private final Spinner<Integer> symmetrySpinner = intSpinner(1, 24, 1);
    private final TextField gammaField = new TextField("2.2");
    private final List<CheckBox> transformationCheckBoxes = new ArrayList<>();
    private final VBox transformationBox = new VBox(4);
    private final ImageView imageView = new ImageView();
    private final ProgressIndicator progressIndicator = new ProgressIndicator();
    private final Button renderButton = new Button("Render");
    private final Button saveButton = new Button("Save PNG");
    private final Label statusLabel = new Label("Ready");

    private FractalImage currentImage;
    private double currentGamma = 2.2;

    @Override
    public void start(Stage stage) {
        createTransformationCheckBoxes(List.of(
                "Linear", "Sinusoidal", "Spherical", "Swirl", "Horseshoe", "Polar",
                "Handkerchief", "Heart", "Disk", "Spiral", "Hyperbolic", "Diamond",
                "Ex", "Julia", "Bent", "Waves", "Fisheye", "Popcorn", "Exponential",
                "Power", "Cosine", "Rings", "Fan", "Eyefish", "Bubble", "Cylinder",
                "Tangent", "Cross", "Collatz", "Mobius", "Blob", "Noise", "Blur",
                "Square", "NotBrokenWaves", "Curl", "Gaussian"
        ));

        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);
        imageView.setFitWidth(900);
        imageView.setFitHeight(650);

        progressIndicator.setVisible(false);
        progressIndicator.setMaxSize(28, 28);
        saveButton.setDisable(true);

        renderButton.setOnAction(event -> render());
        saveButton.setOnAction(event -> save(stage));

        BorderPane root = new BorderPane();
        root.setLeft(createSettingsPane());
        root.setCenter(createPreviewPane());
        root.setBottom(createStatusPane());

        Scene scene = new Scene(root, 1400, 900);
        stage.setTitle("Fractal Flame");
        stage.setScene(scene);
        stage.show();
    }

    private VBox createSettingsPane() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(16));

        addRow(grid, 0, "Width", widthSpinner);
        addRow(grid, 1, "Height", heightSpinner);
        addRow(grid, 2, "Samples", samplesSpinner);
        addRow(grid, 3, "Steps", stepsSpinner);
        addRow(grid, 4, "Threads", threadsSpinner);
        addRow(grid, 5, "Affine count", affineCountSpinner);
        addRow(grid, 6, "Symmetry", symmetrySpinner);
        addRow(grid, 7, "Gamma", gammaField);
        addRow(grid, 8, "Variations", createTransformationScrollPane());

        HBox buttons = new HBox(8, renderButton, saveButton);
        buttons.setPadding(new Insets(0, 16, 16, 16));

        VBox pane = new VBox(12, grid, buttons);
        pane.setMinWidth(280);
        return pane;
    }

    private VBox createPreviewPane() {
        VBox pane = new VBox(imageView);
        pane.setPadding(new Insets(16));
        pane.setAlignment(Pos.CENTER);
        VBox.setVgrow(imageView, Priority.ALWAYS);
        return pane;
    }

    private HBox createStatusPane() {
        HBox pane = new HBox(10, progressIndicator, statusLabel);
        pane.setAlignment(Pos.CENTER_LEFT);
        pane.setPadding(new Insets(8, 16, 12, 16));
        return pane;
    }

    private void render() {
        RenderSettings settings;
        try {
            settings = readSettings();
        } catch (IllegalArgumentException ex) {
            showError("Invalid settings", ex.getMessage());
            return;
        }

        setRenderingState(true);
        statusLabel.setText("Rendering...");

        Task<FractalImage> task = new Task<>() {
            @Override
            protected FractalImage call() {
                SecureRandom random = new SecureRandom();
                List<AffineTransformation> affineTransformations =
                        AffineTransformationFactory.createRandom(settings.affineCount(), random);
                Renderer renderer = new MultiThreadRenderer(
                        settings.sampleCount(),
                        settings.stepsPerSample(),
                        settings.threadCount(),
                        settings.width(),
                        settings.height(),
                        settings.symmetry()
                );
                return renderer.render(settings.transformations(), affineTransformations);
            }
        };

        task.setOnSucceeded(event -> {
            currentImage = task.getValue();
            currentGamma = settings.gamma();
            BufferedImage bufferedImage = ImageUtils.toBufferedImage(currentImage, currentGamma);
            imageView.setImage(SwingFXUtils.toFXImage(bufferedImage, null));
            statusLabel.setText("Render completed");
            setRenderingState(false);
            saveButton.setDisable(false);
        });

        task.setOnFailed(event -> {
            setRenderingState(false);
            Throwable error = task.getException();
            statusLabel.setText("Render failed");
            showError("Render failed", error == null ? "Unknown error" : error.getMessage());
        });

        Thread renderThread = new Thread(task, "fractal-render-task");
        renderThread.setDaemon(true);
        renderThread.start();
    }

    private void save(Stage stage) {
        if (currentImage == null) {
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save fractal image");
        fileChooser.setInitialFileName("fractal-flame.png");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG images", "*.png"));

        File file = fileChooser.showSaveDialog(stage);
        if (file == null) {
            return;
        }

        try {
            ImageUtils.savePng(currentImage, Path.of(file.toURI()), currentGamma);
            statusLabel.setText("Saved: " + file.getAbsolutePath());
        } catch (IOException ex) {
            showError("Save failed", ex.getMessage());
        }
    }

    private RenderSettings readSettings() {
        int width = widthSpinner.getValue();
        int height = heightSpinner.getValue();
        int sampleCount = samplesSpinner.getValue();
        int stepsPerSample = stepsSpinner.getValue();
        int threadCount = threadsSpinner.getValue();
        int affineCount = affineCountSpinner.getValue();
        int symmetry = symmetrySpinner.getValue();
        double gamma = parseGamma();
        List<Transformation> transformations = createTransformations();

        return new RenderSettings(
                width,
                height,
                sampleCount,
                stepsPerSample,
                threadCount,
                affineCount,
                symmetry,
                gamma,
                transformations
        );
    }

    private double parseGamma() {
        try {
            double gamma = Double.parseDouble(gammaField.getText().trim());
            if (gamma <= 0) {
                throw new IllegalArgumentException("Gamma must be greater than 0");
            }
            return gamma;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Gamma must be a number");
        }
    }

    private List<Transformation> createTransformations() {
        List<String> selectedNames = transformationCheckBoxes.stream()
                .filter(CheckBox::isSelected)
                .map(CheckBox::getText)
                .toList();
        if (selectedNames.isEmpty()) {
            throw new IllegalArgumentException("Select at least one variation");
        }
        return selectedNames.stream()
                .map(this::createTransformation)
                .toList();
    }

    private Transformation createTransformation(String name) {
        return switch (name) {
            case "Linear" -> new Linear();
            case "Sinusoidal" -> new Sinusoidal();
            case "Spherical" -> new Spherical();
            case "Swirl" -> new Swirl();
            case "Horseshoe" -> new Horseshoe();
            case "Polar" -> new Polar();
            case "Handkerchief" -> new Handkerchief();
            case "Heart" -> new Heart();
            case "Disk" -> new Disk();
            case "Spiral" -> new Spiral();
            case "Hyperbolic" -> new Hyperbolic();
            case "Diamond" -> new Diamond();
            case "Ex" -> new Ex();
            case "Julia" -> new Julia();
            case "Bent" -> new Bent();
            case "Waves" -> new Waves();
            case "Fisheye" -> new Fisheye();
            case "Popcorn" -> new Popcorn();
            case "Exponential" -> new Exponential();
            case "Power" -> new Power();
            case "Cosine" -> new Cosine();
            case "Rings" -> new Rings();
            case "Fan" -> new Fan();
            case "Eyefish" -> new Eyefish();
            case "Bubble" -> new Bubble();
            case "Cylinder" -> new Cylinder();
            case "Tangent" -> new Tangent();
            case "Cross" -> new Cross();
            case "Collatz" -> new Collatz();
            case "Mobius" -> new Mobius();
            case "Blob" -> new Blob();
            case "Noise" -> new Noise();
            case "Blur" -> new Blur();
            case "Square" -> new Square();
            case "NotBrokenWaves" -> new NotBrokenWaves();
            case "Curl" -> new Curl();
            case "Gaussian" -> new Gaussian();
            default -> throw new IllegalArgumentException("Unknown variation: " + name);
        };
    }

    private void setRenderingState(boolean rendering) {
        renderButton.setDisable(rendering);
        saveButton.setDisable(rendering || currentImage == null);
        progressIndicator.setVisible(rendering);
    }

    private void createTransformationCheckBoxes(List<String> names) {
        transformationCheckBoxes.clear();
        transformationBox.getChildren().clear();

        for (String name : names) {
            CheckBox checkBox = new CheckBox(name);
            checkBox.setSelected("Swirl".equals(name));
            transformationCheckBoxes.add(checkBox);
            transformationBox.getChildren().add(checkBox);
        }
    }

    private ScrollPane createTransformationScrollPane() {
        ScrollPane scrollPane = new ScrollPane(transformationBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(180);
        scrollPane.setMinViewportHeight(140);
        return scrollPane;
    }

    private static Spinner<Integer> intSpinner(int min, int max, int initialValue) {
        Spinner<Integer> spinner = new Spinner<>();
        spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(min, max, initialValue));
        spinner.setEditable(true);
        return spinner;
    }

    private static void addRow(GridPane grid, int row, String label, javafx.scene.Node control) {
        grid.add(new Label(label), 0, row);
        grid.add(control, 1, row);
        GridPane.setHgrow(control, Priority.ALWAYS);
    }

    private static void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private record RenderSettings(
            int width,
            int height,
            int sampleCount,
            int stepsPerSample,
            int threadCount,
            int affineCount,
            int symmetry,
            double gamma,
            List<Transformation> transformations
    ) {
    }
}
