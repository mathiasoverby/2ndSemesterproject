package dk.sdu.ecommerceprototype.dam;

import java.util.UUID;

public class Attributes {
    private String attribute;
    private UUID mediaid;

    public UUID getMediaid() {
        return mediaid;
    }

    public int getId() {
        return id;
    }

    private int id;


    public Attributes(String attribute, UUID mediaid, int id) {
        this.attribute = attribute;
        this.mediaid = mediaid;
        this.id = id;

    }

    public String getAttribute() {
        return attribute;
    }
}
