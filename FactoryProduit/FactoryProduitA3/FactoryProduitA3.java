package FactoryProduit.FactoryProduitA3;
import FactoryProduit.FactoryProduit;
import ProduitA.ProduitA;
import ProduitA.ProduitA3.ProduitA3;

public class FactoryProduitA3 extends FactoryProduit {
    @Override
    public ProduitA createProduitA() {
        return new ProduitA3();
    }
}
