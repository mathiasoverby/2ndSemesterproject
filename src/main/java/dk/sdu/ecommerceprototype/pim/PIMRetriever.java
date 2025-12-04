package dk.sdu.ecommerceprototype.pim;

public class PIMRetriever {
    static private PIMInterface pim = new PIM();

    public static PIMInterface getInstance() {
        return pim;
    }
}
