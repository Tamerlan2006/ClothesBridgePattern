public abstract class Clothes {
    protected ClothesShop shop1;
    protected ClothesShop shop2;

    protected Clothes(ClothesShop shop1, ClothesShop shop2) {
        this.shop1 = shop1;
        this.shop2 = shop2;
    }

    public abstract void showClothes();
}
