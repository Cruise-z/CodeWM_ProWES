#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundaries. It provides methods to check if coordinates
 * are within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the map (default: 20).
     * @param height The height of the map (default: 20).
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map.
     */
    int getHeight() const;

    /**
     * @brief Checks if the given coordinates are within the map boundaries.
     * 
     * @param x The x coordinate to check.
     * @param y The y coordinate to check.
     * @return true if the coordinates are within the map, false otherwise.
     */
    bool isInBounds(int x, int y) const;

    /**
     * @brief Draws the map (placeholder for rendering functionality).
     * 
     * This method could be extended to render the map visually,
     * but for now it serves as a placeholder for potential future implementation.
     */
    void draw() const;

private:
    int width_;  ///< The width of the map
    int height_; ///< The height of the map
};

#endif // MAP_H