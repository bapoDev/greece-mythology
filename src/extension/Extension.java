package extension;

import biome.Biome;
import building.Building;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;


/**
 * Represents an abstract class of an extension. The classes inherited from it allow the management of the game and
 * its unique parameters (different biomes, buildings, etc.)
 */
public abstract class Extension {
    /** @return The list of {@link Biome} available for this extension */
    public abstract Class<? extends Biome>[] getBiomes();
    /** @return The list of {@link Building} available for this extension */
    public abstract Class<? extends Building>[] getBuildings();
    /** @return The Land/Sea ratio value for this extension */
    public abstract float getRatio();

    /**
     * Selects a random biome from the available biomes defined by the implementing class.
     *
     * @return A random class type that extends the {@link Biome} class, chosen from the list of
     *         biomes provided by the {@code getBiomes()} method.
     */
    private Class<? extends Biome> getRandomBiome() {
        Class<? extends Biome>[] biomes = getBiomes();
        return biomes[(int) (Math.random() * biomes.length)];
    }

    /**
     * Selects a random building from the available buildings defined by the implementing class.
     *
     * @return A random class type that extends the {@link Building} class, chosen from the list of
     *         buildings provided by the {@code getBuildings()} method.
     */
    public Class<? extends Building> getRandomBuildings() {
        Class<? extends Building>[] buildings = getBuildings();
        return buildings[(int) (Math.random() * buildings.length)];
    }

    /**
     * Generates an instance of a class chosen at random from the list of the {@code getBiomes()} function which
     * itself returns a list of classes inherited from {@link Biome}
     *
     * @return An instance of a randomly selected class that extends the {@link Biome} class.
     * @throws RuntimeException If an error occurred during the instance creation process
     *      *                   (Bad parameters, illegal access, etc...) a {@link RuntimeException} is thrown.
     */
    public Biome getRandomBiomeInstance() {
        try {
            Class<? extends Biome> classBiome = getRandomBiome();
            Constructor<? extends Biome> constructor = classBiome.getDeclaredConstructor();
            return constructor.newInstance();
        } catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Generates an instance of a class chosen at random from the list of the {@code getBuildings()} function which
     * itself returns a list of classes inherited from {@link Building}
     *
     * @return An instance of a randomly selected class that extends the {@link Building} class.
     * @throws RuntimeException If an error occurred during the instance creation process
     *                          (Bad parameters, illegal access, etc...) a {@link RuntimeException} is thrown.
     */
    public Building getRandomBuildingInstance() {
        try {
            Class<? extends Building> classBuilding = getRandomBuildings();
            Constructor<? extends Building> constructor = classBuilding.getDeclaredConstructor();
            return constructor.newInstance();
        } catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
