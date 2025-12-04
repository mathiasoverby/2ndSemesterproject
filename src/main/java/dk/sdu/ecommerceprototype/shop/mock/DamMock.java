package dk.sdu.ecommerceprototype.shop.mock;

import dk.sdu.ecommerceprototype.shop.interfaces.DamInterface;
import dk.sdu.ecommerceprototype.shop.interfaces.OmsInterface;
import javafx.scene.image.Image;

import java.io.File;
import java.util.ArrayList;
import java.util.Random;

public class DamMock implements DamInterface {

    private ArrayList<File> images = new ArrayList<>() {
        {
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/iphone.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/laptop.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitor2.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitorarm.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/mouse.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/tablet.jpeg"));

            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/iphone.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/laptop.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitor2.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitorarm.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/mouse.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/tablet.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/iphone.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/laptop.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitor2.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitorarm.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/mouse.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/tablet.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/iphone.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/laptop.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitor2.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitorarm.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/mouse.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/tablet.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/iphone.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/laptop.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitor2.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/monitorarm.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/mouse.jpeg"));
            add(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/tablet.jpeg"));

        }
    };

    @Override
    public File getMedia(int id) {
        return images.get(id-1);
    }
}
