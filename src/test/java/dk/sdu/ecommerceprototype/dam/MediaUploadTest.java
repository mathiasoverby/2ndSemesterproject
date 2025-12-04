package dk.sdu.ecommerceprototype.dam;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.dam.providers.LocalStorageProvider;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

public class MediaUploadTest {

    @Test
    public void uploadTestImage() throws URISyntaxException, IOException {
        LocalStorageProvider provider = LocalStorageProvider.getinstance();

        File inputFile = new File(Root.getFxmlFile("dam/images/testimage.png").toURI());

        Media uploadedImage = provider.uploadMedia(inputFile);

        assertEquals("png", uploadedImage.getFileType());
        assertEquals("testimage", uploadedImage.getName());


        // Test getting the image
        Media fetchedMedia = provider.getMedia(uploadedImage.getUuid());
        assertNotNull(fetchedMedia);
        assertEquals(fetchedMedia.getUuid(), uploadedImage.getUuid());

        assertEquals(1, provider.listMedia().size());


        // Delete image
        boolean res = provider.deleteMedia(fetchedMedia.getUuid());

        assertNull(provider.getMedia(fetchedMedia.getUuid()));
        assertTrue(res);
    }
}
