#ifndef MAP_H
#define MAP_H

/**
 * @brief Game map class
 * 
 * This class represents the game map, handling its dimensions,
 * boundaries, and drawing operations.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the game map
     * @return Width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the game map
     * @return Height of the map
     */
    int getHeight() const;

    /**
     * @brief Check if a position is within the map boundaries
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return True if position is within boundaries, false otherwise
     */
    bool isInBounds(int x, int y) const;

    /**
     * @brief Draw the game map
     * 
     * This method outputs the current state of the game map to the console.
     * It shows the boundaries and any game elements present on the map.
     */
    void draw() const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H