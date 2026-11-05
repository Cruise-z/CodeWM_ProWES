#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing field for the snake game, including
 * its dimensions and validation of positions. It ensures that game entities
 * stay within valid boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object with specified dimensions.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    Map(int width, int height);

    /**
     * @brief Check if a given position is valid (within map boundaries).
     * 
     * @param x The x-coordinate to validate.
     * @param y The y-coordinate to validate.
     * @return true if the position is within the map boundaries.
     * @return false if the position is outside the map boundaries.
     */
    bool isValidPosition(int x, int y) const;

    /**
     * @brief Get the width of the map.
     * 
     * @return int The width of the game map.
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map.
     * 
     * @return int The height of the game map.
     */
    int getHeight() const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H