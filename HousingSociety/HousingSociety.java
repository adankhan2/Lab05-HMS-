public class HousingSociety {

    private String name;
    private Block[] blocks;
    private int size;

    public HousingSociety(String name) {
        this.name = name;
        blocks = new Block[3];
        blocks[0] = new Block("A");
        blocks[1] = new Block("B");
        blocks[2] = new Block("C");
        size = 3;
    }

    public Block getBlock(String blockName) {
        for (int i = 0; i < size; i++) {
            if (blocks[i].getName().equals(blockName)) {
                return blocks[i];
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }
}
