package dk.sdu.ecommerceprototype.dam.interfaces;

import dk.sdu.ecommerceprototype.dam.Media;
import dk.sdu.ecommerceprototype.dam.MediaFolder;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface MediaStorageProvider {

    Collection<Media> listMedia();

    Media uploadMedia(File inputFile, Optional<Integer> folder_id) throws IOException;

    Media getMedia(UUID UUID);

    Media getMedia(String attributeKey, String attributeValue);

    public ArrayList<Media> getMediaByProductId(int productId);

    ArrayList<Media> getMediaByFolderId(Optional<Integer> folderId);

    ArrayList<MediaFolder> getFolders(Optional<Integer> parentFolderId);

    ArrayList<MediaFolder> getFolderPath(MediaFolder folder);


    ArrayList<Media> searchMedia(String query);

    MediaFolder getFolderById(int folder_id);


    MediaFolder createFolder(String name, Optional<Integer> parentId);

    boolean deleteFolder(MediaFolder folder);


    boolean deleteMedia(UUID UUID);
}
