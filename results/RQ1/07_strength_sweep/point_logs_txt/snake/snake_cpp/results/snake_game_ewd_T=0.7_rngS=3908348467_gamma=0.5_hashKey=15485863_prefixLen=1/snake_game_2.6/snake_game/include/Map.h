#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundary checks. It provides methods for drawing
 * the map and validating positions within the game area.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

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

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return True if the position is within the map, false otherwise
     */
    bool isInBounds(int x, int y) const;

    /**
     * @brief Draws the current state of the map.
     * 
     * This method outputs the visual representation of the map to the console.
     * It shows the boundaries and any game elements (snake, food) present.
     */
    void draw() const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H