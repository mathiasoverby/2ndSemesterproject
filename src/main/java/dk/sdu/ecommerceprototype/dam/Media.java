package dk.sdu.ecommerceprototype.dam;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.dam.providers.DatabaseStorageProvider;
import dk.sdu.ecommerceprototype.dam.interfaces.MediaTableItem;
import javafx.scene.image.Image;

import java.net.URL;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

public class Media implements MediaTableItem {
    /*
    name
    file type
    size
    constructor
    attributes
    path


     */

    private UUID uuid;
    private String name;

    private String fileType;

    private Date createdAt;

    private  Integer parent_id;

    private final MediaFolder parent_folder;

    public String getName() {
        return name;
    }

    public String getFileType() {
        return fileType;
    }

    public URL getPath() {
        return path;
    }

    public Date getCreatedAt() {
        return  createdAt;
    }

    private URL path;

    public UUID getUuid() {
        return uuid;
    }

    public Media(UUID uuid, String name, String fileType, URL path, Optional<Integer> parent_id) {
        this.uuid = uuid;
        this.name = name;
        this.fileType = fileType;
        this.path = path;
        this.createdAt = new Date();
        this.parent_id = parent_id.get();
        this.parent_folder = DatabaseStorageProvider.getInstance().getFolderById(parent_id.get());
    }

    public Media(UUID uuid, String name, String fileType, Date createdAt, URL path, Optional<Integer> parent_id) {
        this.uuid = uuid;
        this.name = name;
        this.fileType = fileType;
        this.path = path;
        this.createdAt = createdAt;
        this.parent_id = parent_id.get();
        this.parent_folder = DatabaseStorageProvider.getInstance().getFolderById(parent_id.get());
    }


    public URL getPlaceholderIcon() {
        return switch (this.fileType) {
            case "pdf" -> Root.getFxmlFile("dam/images/pdf-icon.png");
            case "mp3", "wav", "aiff" -> Root.getFxmlFile("dam/images/audio-icon.png");
            case null, default -> Root.getFxmlFile("dam/images/generic-icon.png");
        };
    }

    public boolean isImage() {
        return switch (this.fileType) {
            case "jpeg", "jpg", "webp", "png", "ico" -> true;
            case null, default -> false;
        };
    }


    public Image asFxImage() {
        return new Image(this.path.toString());
    }

    public MediaFolder getFolder() {
        return parent_folder;
    }
}
