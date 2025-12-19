package FactoryProduit.FactoryProduitA1;
import FactoryProduit.FactoryProduit;
import ProduitA.ProduitA;
import ProduitA.ProduitA1.ProduitA1;

public class FactoryProduitA1 extends FactoryProduit {
    @Override
    public ProduitA createProduitA() {
        return new ProduitA1();
    }
}
