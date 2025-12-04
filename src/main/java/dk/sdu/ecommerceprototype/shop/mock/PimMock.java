package dk.sdu.ecommerceprototype.shop.mock;

import dk.sdu.ecommerceprototype.shop.backend.Category;
import dk.sdu.ecommerceprototype.shop.backend.Product;

import java.util.ArrayList;
import java.util.List;

public class PimMock implements dk.sdu.ecommerceprototype.shop.interfaces.PimInterface {

    List<Product> products;

    public PimMock() {
        this.products = new ArrayList<>();
        products.add(new Product(1499.99, "UltraView 4K Monitor", 1,"32-inch 4K UHD Monitor",
                "Delivers stunning ultra HD picture quality for work or play.",
                1, "", List.of("Monitors", "Electronics")));
        products.add(new Product(199.99, "Quantum Wireless Mouse",  2,"Ergonomic wireless mouse",
                "Precision pointing and clicking for productivity and gaming.",
                2, "179.99", List.of("Accessories", "Computer")));
        products.add(new Product(799.99, "Dronex Pro",  3,"Compact Drone",
                "Lightweight, foldable drone with 4K camera and 30-minute flight time.",
                3, "", List.of("Drones", "Cameras")));
        products.add(new Product(1299, "Alpha SmartPhone 256GB", 4, "Flagship Smartphone",
                "Latest model with A1 chip, triple-camera system, and water-resistant design.",
                4, "999.79", List.of("Smartphones")));
        products.add(new Product(999.99, "Techie Pro Laptop", 5, "Ultimate performance laptop",
                "High-performance laptop with 16GB RAM and 1TB SSD for professional use.",
                5, "", List.of("Computers", "Laptops")));
        products.add(new Product(199.99, "Wireless Ergo Keyboard", 6, "Comfortable and sleek",
                "Ergonomic wireless keyboard with long battery life and comfortable design.",
                6, "", List.of("Accessories", "Keyboards")));
        products.add(new Product(299.99, "SuperSound Headphones",  7,"Noise Cancelling",
                "Wireless Over-Ear Headphones with High-Resolution sound quality and active noise cancellation.",
                7, "189.49", List.of("Accessories", "Audio")));
        products.add(new Product(499.99, "ProGaming Console", 8, "Next-gen gaming",
                "Next-gen gaming console with ultra-high-speed SSD and immersive graphics.",
                8, "", List.of("Gaming", "Consoles")));
        products.add(new Product(2499.99, "Predator X27", 9, "High-End 17'' Gaming Laptop",
                "The Predator X27 packs a powerful Intel i9 processor with a Nvidia RTX 3080 GPU to deliver uncompromised gaming performance.",
                9, "1899.99", List.of("Laptop", "Gaming", "High-Performance")));
        products.add(new Product(1499.99, "CrystalView 4K Smart TV", 10, "55'' 4K UHD Smart Television",
                "Experience lifelike picture quality and cutting-edge AI features with the CrystalView 55-inch 4K Smart TV.",
                10, "", List.of("Television", "Home Entertainment", "Smart TV")));
        products.add(new Product(1299, "SkyScout Pro", 11, "Professional Drone with 4K Camera",
                "Capture stunning aerial footage with the SkyScout Pro, featuring 4K video, advanced stabilization, and a 30-minute flight time.",
                11, "", List.of("Drone", "Camera", "Professional")));
        products.add(new Product(59.99, "EnduroRun Smartwatch", 12, "Fitness and Connectivity",
                "A smartwatch that keeps track of your fitness goals and keeps you connected on the go.",
                12, "49.79", List.of("Wearables", "Smartwatch")));
        products.add(new Product(89.99, "RapidCharge Power Bank", 13, "High Capacity",
                "Portable high-capacity charger that keeps your devices powered up all day.",
                13, "", List.of("Accessories", "Charger")));
        products.add(new Product(250, "TabletPro 8", 14, "Portable Entertainment",
                "A high-resolution tablet with an 8-inch screen perfect for movies and games on the go.",
                14, "239.89", List.of("Tablets", "Electronics")));
        products.add(new Product(129.99, "StereoBox Bluetooth Speaker", 15, "Room-filling Sound",
                "Portable Bluetooth speaker with deep bass and crystal clear highs.",
                15, "", List.of("Speakers", "Audio")));
        products.add(new Product(329.99, "Virtualizer VR Headset", 16, "Immersive Experience",
                "Step into virtual worlds with our cutting edge VR headset technology.",
                16, "", List.of("VR", "Gaming", "Electronics")));
        products.add(new Product(599.99, "PhotoMax DSLR Camera", 17, "For Enthusiasts and Pros",
                "DSLR camera with a 24.2 MP sensor for stunning photography.",
                17, "399.89", List.of("Cameras", "Photography")));
        products.add(new Product(49.99, "ArcadeStick Classic", 18, "Retro Gaming",
                "Classic arcade gaming stick with a selection of retro games.",
                18, "", List.of("Gaming", "Retro")));
        products.add(new Product(299.99, "BeatJam Mixer", 19, "DJ's Delight",
                "4-channel mixer for the aspiring DJ, complete with sound effects.",
                19, "", List.of("Audio", "Music Equipment")));
        products.add(new Product(119.99, "CineHome Projector", 20, "Big Screen Anywhere",
                "Compact and portable projector that turns any space into a home theater.",
                20, "49.99", List.of("Projectors", "Home Entertainment")));
        products.add(new Product(79.99, "SpeedLink Gaming Mouse", 21, "Responsive Gaming Mouse",
                "Responsive gaming mouse with customizable buttons and RGB lighting for the avid gamer.",
                21, "", List.of("Accessories", "Computer", "Gaming")));
        products.add(new Product(39.99, "FlexiStand Phone Holder", 22, "Adjustable Phone Stand",
                "Convenient and adjustable phone stand perfect for video calls or watching content hands-free.",
                22, "", List.of("Accessories", "Smartphone")));
        products.add(new Product(279.99, "SoundBar Plus", 23, "Wireless SoundBar",
                "Sleek soundbar with wireless subwoofer providing rich bass and clear audio for your entertainment system.",
                23, "269.69", List.of("Audio", "Home Entertainment")));
        products.add(new Product(750, "ProTab 11", 24, "Latest Generation Tablet",
                "Sleek and powerful tablet with 11-inch display and studio-quality speakers for multimedia and productivity.",
                24, "204.59", List.of("Tablets", "Electronics", "Computers")));
        products.add(new Product(1800, "Omega Gaming Rig", 25, "Desktop Gaming PC",
                "High-end gaming PC with the latest CPU and GPU to handle the most demanding games and software.",
                25, "", List.of("Computers", "Gaming", "Desktops")));
        products.add(new Product(60, "EcoDot Smart Speaker", 26, "Smart Home Speaker",
                "Compact smart home speaker with voice assistant compatibility for controlling your smart home.",
                26, "", List.of("Smart Home", "Speakers")));
        products.add(new Product(89.99, "StreamMaster Webcam", 27, "HD Streaming Webcam",
                "High-definition webcam with autofocus and built-in microphone for streaming and video conferences.",
                27, "79.99", List.of("Accessories", "Computer")));
        products.add(new Product(99.99, "MultiSync Keyboard", 28, "Multi-Device Keyboard",
                "Bluetooth keyboard that can sync with multiple devices for seamless transition between typing tasks.",
                28, "89.99", List.of("Accessories", "Computer", "Keyboards")));
        products.add(new Product(499.99, "UltraCast Smart TV Stick", 29, "Streaming Media Player",
                "Turn any TV into a smart TV with this powerful streaming stick for entertainment at your fingertips.",
                29, "", List.of("Television", "Home Entertainment", "Smart TV")));
        products.add(new Product(199.99, "RoboVac 11", 30, "Smart Robotic Vacuum",
                "Efficient and quiet robotic vacuum cleaner that keeps your floors spotless with smart navigation.",
                30, "179.89", List.of("Home Appliances", "Smart Home")));
    }

    @Override
    public Product getProduct(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                return products.get(i);
            }
        }
        return null;
    }

    @Override
    public List<Product> getByCategory(String category) {
        ArrayList<Product> results = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCategories().contains(category)) {
                results.add(products.get(i));
            }
        }
        return results;
    }

    @Override
    public List<Product> getBySale(String sale) {
        ArrayList<Product> results = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (!products.get(i).getSale().isEmpty()) {
                results.add(products.get(i));
            }
        }
        return results;
    }

    @Override
    public List<Product> getByName(String name) {
        ArrayList<Product> results = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(products.get(i));
            }
        }
        return results;
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> allCategories = new ArrayList<>();
        for (Product product : products) {
            for (String category : product.getCategories()) {
                if (allCategories.stream().noneMatch(c -> c.getName().equals(category))) {
                    allCategories.add(new Category(0, category));
                }
            }
        }
        return allCategories;
    }
}