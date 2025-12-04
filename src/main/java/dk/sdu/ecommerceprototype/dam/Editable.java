package dk.sdu.ecommerceprototype.dam;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.dam.providers.DatabaseStorageProvider;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.IntBuffer;
import java.nio.file.Files;
import java.util.Optional;


public class Editable {

    @FXML
    private ImageView Editbillede;
    @FXML
    private ChoiceBox<String> Resolution;
    ObservableList<String> resolution = FXCollections.observableArrayList("200x200", "400x400", "1080x1080");
    Media currentMedia = MediaUploader.currentMedia.getValue();
    BufferedImage newImage;

    boolean imageWasEdited = false;


    @FXML
    private void initialize() {
        try {
            newImage = ImageIO.read(currentMedia.getPath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Resolution.setItems(resolution);
        Resolution.setValue("Set Resolution");

        Image currentMediaImage = currentMedia.asFxImage();
        Editbillede.setImage(currentMediaImage);
        Editbillede.setFitWidth(currentMediaImage.getWidth());
        Editbillede.setFitHeight(currentMediaImage.getHeight());
        Editbillede.setPreserveRatio(false);
    }



    @FXML
    void Test(MouseEvent event) {
        if (Resolution.getValue() == "200x200") {
            Editbillede.setFitHeight(200);
            Editbillede.setFitWidth(200);
        } else if (Resolution.getValue() == "400x400") {
            Editbillede.setFitHeight(400);
            Editbillede.setFitWidth(400);
        } else if (Resolution.getValue() == "1080x1080") {
            Editbillede.setFitHeight(1080);
            Editbillede.setFitWidth(1080);
        }
        this.imageWasEdited = true;
    }
    private Image getImage(BufferedImage img){
        BufferedImage newImg = new BufferedImage(img.getWidth(), img.getHeight(), BufferedImage.TYPE_INT_ARGB);
        newImg.createGraphics().drawImage(img, 0, 0, img.getWidth(), img.getHeight(), null);


        int[] type_int_agrb = ((DataBufferInt) newImg.getRaster().getDataBuffer()).getData();
        IntBuffer buffer = IntBuffer.wrap(type_int_agrb);

        PixelFormat<IntBuffer> pixelFormat = PixelFormat.getIntArgbPreInstance();
        PixelBuffer<IntBuffer> pixelBuffer = new PixelBuffer(newImg.getWidth(), newImg.getHeight(), buffer, pixelFormat);
        return new WritableImage(pixelBuffer);
    }
    private int getFontSize() {
        if (newImage.getWidth() >= 1080) {
            System.out.println(newImage.getWidth());
            return 100;
        } else if (newImage.getWidth() >= 400 && newImage.getWidth() < 1080) {
            return 80;
        } else if(newImage.getWidth() >= 200 && newImage.getWidth() < 400){
            System.out.println(newImage.getWidth());
            return 40;

        } else {
            return 20;
        }
    }
    @FXML
    void waterMark (ActionEvent event) {
        Optional<String> Watermark;

        TextInputDialog td = new TextInputDialog("Enter your Watermark-word");
        td.setTitle("Creating Watermark");
        td.setHeaderText("Write your watermark in the box below");
        Watermark = td.showAndWait();
        if(Watermark.isPresent()) {

            Graphics graphics = newImage.getGraphics();
            graphics.setFont(new Font("Arial", Font.PLAIN, getFontSize()));
            graphics.setColor(new Color(255, 30, 0, 100));
            FontMetrics fm = graphics.getFontMetrics();
            int textLenght = fm.stringWidth(Watermark.get());

            graphics.drawString(Watermark.get(), (newImage.getWidth() - textLenght) / 2, (newImage.getHeight() + fm.getHeight()) / 2);
            Editbillede.setImage(getImage(newImage));
            this.imageWasEdited = true;
        }


    }
    @FXML
    void complete(MouseEvent event) {
        Media currentMedia = MediaUploader.currentMedia.getValue();
        if (imageWasEdited) {
            try {
                java.awt.Image resized = newImage.getScaledInstance((int) Editbillede.getFitWidth(), (int) Editbillede.getFitHeight(), java.awt.Image.SCALE_SMOOTH);

                File tmpFile = (Files.createTempFile(currentMedia.getName() + "-resized", '.' + currentMedia.getFileType())).toFile();
                BufferedImage tmpBuffer = new BufferedImage((int) Editbillede.getFitWidth(), (int) Editbillede.getFitHeight(), BufferedImage.TYPE_INT_ARGB);
                tmpBuffer.getGraphics().drawImage(resized, 0, 0, null);
                ImageIO.write(tmpBuffer, currentMedia.getFileType(), tmpFile);

                DatabaseStorageProvider provider = DatabaseStorageProvider.getInstance();

                provider.uploadMedia(tmpFile,MediaUploader.getCurrentFolderId());

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            URL res = Root.getFxmlFile("dam/upload.fxml");
            FXMLLoader loader = new FXMLLoader(res);
            Parent root = loader.load();
            Scene scene = new Scene(root, stage.getScene().getWidth(), stage.getScene().getHeight());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
