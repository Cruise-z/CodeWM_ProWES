#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries
 * 
 * This class manages the game map dimensions and provides functionality
 * to validate positions within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Check if a given position is valid (within map boundaries)
     * 
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the position is valid (within bounds)
     * @return false if the position is outside the map boundaries
     */
    bool isValidPosition(int x, int y) const;

    /**
     * @brief Get the width of the game map
     * 
     * @return int The width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the game map
     * 
     * @return int The height of the map
     */
    int getHeight() const;

private:
    int width_;     ///< Width of the game map
    int height_;    ///< Height of the game map
};

#endif // MAP_H