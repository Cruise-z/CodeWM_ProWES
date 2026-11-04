#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundary constraints. It provides functionality for
 * drawing the map and checking if positions are within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object.
     * 
     * Initializes the map with specified width and height dimensions.
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the game map.
     * 
     * @return int The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Get the height of the game map.
     * 
     * @return int The height of the map.
     */
    int getHeight() const;

    /**
     * @brief Check if a given position is within the map boundaries.
     * 
     * @param position The position to check as a pair of x and y coordinates.
     * @return true if the position is within the map boundaries.
     * @return false if the position is outside the map boundaries.
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draw the current state of the game map.
     * 
     * Renders the map with appropriate visual representation.
     * This is a placeholder method for potential future UI implementation.
     */
    void draw() const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H