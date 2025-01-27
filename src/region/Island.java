package region;

import java.util.Collection;
import java.util.LinkedList;

public class Island {
    private final LinkedList<Biome> biomes;

    public Island() {
        this.biomes = new LinkedList<>();
    }

    /**
     * Appends the specified element to the end of this list.
     *
     * @param biome The element to add at the end of the list.
     * */
    public void add(Biome biome){
        this.biomes.add(biome);
    }

    /**
     * Appends the specified element to the end of this list.
     *
     * @param biomes The elements to add at the end of the list.
     * */
    public void addAll(Collection<Biome> biomes){
        this.biomes.addAll(biomes);
    }

    /**
     * Remove the specified element to this list.
     *
     * @param biome The element to remove.
     * @return The element removed.
     * */
    public Biome remove(Biome biome){
        return remove(this.biomes.indexOf(biome));
    }

    /**
     * Remove the specified element to this list.
     *
     * @param index The idex of the element to remove.
     * @return The element removed.
     * */
    public Biome remove(int index){
        return this.biomes.remove(index);
    }
}
