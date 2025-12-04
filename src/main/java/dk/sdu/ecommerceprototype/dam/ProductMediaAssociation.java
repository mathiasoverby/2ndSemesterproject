package dk.sdu.ecommerceprototype.dam;

import java.util.UUID;

public class ProductMediaAssociation {



    private final int productId;

    private final UUID mediaId;

    private final int id;


    public ProductMediaAssociation(int id, int productId, UUID mediaId) {
        this.id = id;
        this.productId = productId;
        this.mediaId = mediaId;
    }

    public int getProductId() {
        return productId;
    }

    public UUID getMediaId() {
        return mediaId;
    }

    public int getId() {
        return id;
    }
}
