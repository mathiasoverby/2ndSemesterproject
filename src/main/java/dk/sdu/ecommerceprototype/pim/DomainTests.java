package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.pim.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;


class DomainTests {

    PIM pimInterface = new PIM();


    @Test
    public void ProductSearch() {
        pimInterface.CreateProduct("n","d","c", 2);
        pimInterface.CreateProduct("n","d","c", 2);
    }

    @Test
    public void CreateCategory() {
        String n = "Hammer";
        pimInterface.CreateCategory(n);

    }

    @Test
    public void DeleteCategory() {
        String n = "Hammer";
        pimInterface.CreateCategory(n);
        pimInterface.DeleteCategory(n);

    }

    @Test
    public void AssignCategory() {
        pimInterface.CreateProduct("n","d","c", 2);
        pimInterface.AssignCategory(1, "Hammer");
        assertEquals(pimInterface.getProduct(1).getCategory(), "Hammer");
    }



}
