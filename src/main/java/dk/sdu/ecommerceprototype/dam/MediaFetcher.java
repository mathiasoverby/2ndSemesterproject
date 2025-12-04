package dk.sdu.ecommerceprototype.dam;

import dk.sdu.ecommerceprototype.dam.interfaces.MediaFetcherInterface;
import dk.sdu.ecommerceprototype.dam.providers.DatabaseStorageProvider;

import java.util.ArrayList;

public class MediaFetcher implements MediaFetcherInterface {

    DatabaseStorageProvider data = DatabaseStorageProvider.getInstance();

    @Override
    public Media getMedia(String UUID) {
        return data.getMedia(java.util.UUID.fromString(UUID));
    }

    @Override
    public Media getMedia(String attributeKey, String attributeValue) {
        return data.getMedia(attributeKey, attributeValue);
    }

    @Override
    public ArrayList<Media> getMediaByProductId(int productId) {
        return data.getMediaByProductId(productId);
    }

    @Override
    public boolean deleteMedia(String UUID) {
        return data.deleteMedia(java.util.UUID.fromString(UUID));
    }
}
