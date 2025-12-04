module dk.sdu.ecommerceprototype {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    requires junit;
    requires org.apache.commons.io;
    requires java.sql;
    requires postgresql;
    requires io.github.cdimascio.dotenv.java;
    requires java.desktop;
    requires com.google.gson;



    exports dk.sdu.ecommerceprototype;
    exports dk.sdu.ecommerceprototype.dam;
    exports dk.sdu.ecommerceprototype.oms;
    exports dk.sdu.ecommerceprototype.shop.frontend;
    exports dk.sdu.ecommerceprototype.cms.presentation;
    exports dk.sdu.ecommerceprototype.pim;

    opens dk.sdu.ecommerceprototype.pim to com.google.gson, javafx.fxml;
    opens dk.sdu.ecommerceprototype to javafx.fxml;
    opens dk.sdu.ecommerceprototype.dam to javafx.fxml;
    opens dk.sdu.ecommerceprototype.cms to javafx.fxml;
    opens dk.sdu.ecommerceprototype.shop to javafx.fxml;
    opens dk.sdu.ecommerceprototype.oms to javafx.fxml;
    exports dk.sdu.ecommerceprototype.pim.Obsolete;
    opens dk.sdu.ecommerceprototype.pim.Obsolete to javafx.fxml;

    opens dk.sdu.ecommerceprototype.shop.frontend to javafx.fxml;
    opens dk.sdu.ecommerceprototype.cms.presentation to javafx.fxml;
    exports dk.sdu.ecommerceprototype.cms.interfaces;
    opens dk.sdu.ecommerceprototype.cms.interfaces to javafx.fxml;
    exports dk.sdu.ecommerceprototype.cms.domain;
    opens dk.sdu.ecommerceprototype.cms.domain to javafx.fxml;
    exports dk.sdu.ecommerceprototype.dam.interfaces;
    opens dk.sdu.ecommerceprototype.dam.interfaces to javafx.fxml;
}
