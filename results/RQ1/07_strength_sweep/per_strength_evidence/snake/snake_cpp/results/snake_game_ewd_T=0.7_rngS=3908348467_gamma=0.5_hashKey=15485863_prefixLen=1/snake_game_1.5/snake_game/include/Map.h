#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class handles the game grid dimensions and provides
 * methods for drawing the map and checking boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map.
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map.
     */
    int GetHeight() const;

    /**
     * @brief Draws the game map.
     * 
     * This method could be used to render the map to the screen
     * or log its state for debugging purposes.
     */
    void Draw() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return true if the position is within the map, false otherwise.
     */
    bool IsWithinBounds(int x, int y) const;

private:
    int width_;   ///< The width of the game map
    int height_;  ///< The height of the game map
};

#endif // MAP_H