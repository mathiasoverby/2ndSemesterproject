package dk.sdu.ecommerceprototype.dam.providers;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.dam.Media;
import dk.sdu.ecommerceprototype.dam.MediaFolder;
import dk.sdu.ecommerceprototype.dam.interfaces.MediaStorageProvider;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.util.*;

import org.apache.commons.io.FilenameUtils;


public class LocalStorageProvider implements MediaStorageProvider {
    private static LocalStorageProvider instance;

    private LocalStorageProvider(){

    }
    public static LocalStorageProvider getinstance(){
        if(instance != null ){
        return instance;
        }
        instance = new LocalStorageProvider();
        return instance;

    }
    private HashMap<UUID, Media> mediaCollection = new HashMap<>();


    @Override
    public Collection<Media> listMedia() {
        return mediaCollection.values();
    }

    @Override
    public Media uploadMedia(File inputFile, Optional<Integer> folder_id) throws MalformedURLException {
        UUID uuid = UUID.randomUUID();
        String fileExtension = FilenameUtils.getExtension(inputFile.getName());
        String fileName = FilenameUtils.getBaseName(inputFile.getName());


        File outputFile = null;

        try {
            outputFile = FileWriterProvider.writeFile(inputFile, uuid.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Media media = new Media(uuid, fileName, fileExtension, outputFile.toURL(), null);

        mediaCollection.put(uuid, media);
        return media;
    }

    @Override
    public Media getMedia(UUID UUID) {
        return mediaCollection.get(UUID);

    }

    @Override
    public Media getMedia(String attributeKey, String attributeValue) {
        return null;
    }

    @Override
    public ArrayList<Media> getMediaByProductId(int productId) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public ArrayList<Media> getMediaByFolderId(Optional<Integer> folderId) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public ArrayList<MediaFolder> getFolders(Optional<Integer> parentFolderId) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public ArrayList<MediaFolder> getFolderPath(MediaFolder folder) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public ArrayList<Media> searchMedia(String query) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public MediaFolder getFolderById(int folder_id) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public MediaFolder createFolder(String name, Optional<Integer> parentId) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public boolean deleteFolder(MediaFolder folder) {
        throw new UnsupportedOperationException("Not supported for local storage provider");
    }

    @Override
    public boolean deleteMedia(UUID UUID) {
        Media media = this.getMedia(UUID);

        mediaCollection.remove(UUID);
        File file = new File(media.getPath().getFile());
        return file.delete();
    }

}
