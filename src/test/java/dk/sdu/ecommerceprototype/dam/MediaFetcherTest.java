package dk.sdu.ecommerceprototype.dam;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class MediaFetcherTest {
    @Test
    public void returnsImageTest() {
        MediaFetcher fetcher = new MediaFetcher();
        Media testimage = fetcher.getMedia("1234");
        assertEquals("testimage", testimage.getName());
        assertNotEquals("jpg", testimage.getFileType());
        assertEquals("png", testimage.getFileType());
        assertNotNull(testimage.getPath());
    }
}
