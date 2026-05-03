class LostItem extends Item {

    public LostItem(int id, String name) {
        super(id, name);
    }

    public String getType() {
        return "Lost";
    }
}