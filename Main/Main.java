package Main;

public class Main {
    public static void main(String[] args) {
        FactoryProduit.FactoryProduit factoryA1 = new FactoryProduit.FactoryProduitA1.FactoryProduitA1();
        ProduitA.ProduitA produitA1 = factoryA1.creerProduitA();
        produitA1.methodeA();

        FactoryProduit.FactoryProduit factoryA2 = new FactoryProduit.FactoryProduitA2.FactoryProduitA2();
        ProduitA.ProduitA produitA2 = factoryA2.creerProduitA();
        produitA2.methodeA();

        FactoryProduit.FactoryProduit factoryA3 = new FactoryProduit.FactoryProduitA3.FactoryProduitA3();
        ProduitA.ProduitA produitA3 = factoryA3.creerProduitA();
        produitA3.methodeA();
    }
}