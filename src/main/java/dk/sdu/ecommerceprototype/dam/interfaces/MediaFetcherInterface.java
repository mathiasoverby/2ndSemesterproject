package dk.sdu.ecommerceprototype.dam.interfaces;

import dk.sdu.ecommerceprototype.dam.Media;

import java.util.ArrayList;

public interface MediaFetcherInterface {

    Media getMedia(String UUID);

    Media getMedia(String attributeKey, String attributeValue);

    ArrayList<Media> getMediaByProductId(int productId);

    boolean deleteMedia(String UUID);

}

