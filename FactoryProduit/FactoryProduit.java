package FactoryProduit;
import ProduitA.ProduitA;
public abstract class FactoryProduit {
    public  ProduitA creerProduitA(){
        return createProduitA();
    }
    public abstract ProduitA createProduitA();
}
