package dk.sdu.ecommerceprototype.dam;

import dk.sdu.ecommerceprototype.dam.interfaces.MediaTableItem;

public class MediaFolder implements MediaTableItem {
    private String name;



    private int id;
    private Integer parent_id;


    public MediaFolder(int id, String name, Integer parent_id) {
        this.id = id;
        this.name = name;
        this.parent_id = parent_id;
    }


    @Override
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public Integer getParentId() {
        return parent_id;
    }
}
