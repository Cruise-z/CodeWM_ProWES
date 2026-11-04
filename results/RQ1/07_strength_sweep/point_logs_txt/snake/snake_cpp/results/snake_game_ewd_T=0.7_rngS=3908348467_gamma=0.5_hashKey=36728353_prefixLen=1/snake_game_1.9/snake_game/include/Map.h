#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map defining boundaries and layout.
 * 
 * The Map class manages the game boundaries and provides methods to
 * validate positions within the map. It defines the playable area
 * where the snake can move and where food can be generated.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * Initializes the game map with given width and height. The map
     * defines the boundaries within which the snake can move.
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Checks if a given position is valid within the map boundaries.
     * 
     * Validates whether the specified coordinates are within the playable
     * area of the map, excluding the boundary edges.
     * 
     * @param x The x-coordinate to validate
     * @param y The y-coordinate to validate
     * @return true if the position is valid, false otherwise
     */
    bool isValidPosition(int x, int y) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map
     */
    int getHeight() const;

private:
    /** @brief The width of the game map */
    int width_;
    
    /** @brief The height of the game map */
    int height_;
};

#endif // MAP_H