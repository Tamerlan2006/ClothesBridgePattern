public class ClientBridgePattern {
    public static void main(String[] args) {
        Clothes clothes1 = new Shirt(new Produce(), new Release());
        clothes1.showClothes();
    }
}
