public class Shirt extends Clothes{
    public Shirt(ClothesShop shop1, ClothesShop shop2) {
        super(shop1, shop2);
    }

    @Override
    public void showClothes() {
        System.out.println("Shirt ");
        shop1.makeClothes();
        shop2.makeClothes();
    }
}
