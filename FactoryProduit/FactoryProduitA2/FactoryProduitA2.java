package FactoryProduit.FactoryProduitA2;
import FactoryProduit.FactoryProduit;
import ProduitA.ProduitA;
import ProduitA.ProduitA2.ProduitA2;

public class FactoryProduitA2 extends FactoryProduit {
    @Override
    public ProduitA createProduitA() {
        return new ProduitA2();
    }
}
