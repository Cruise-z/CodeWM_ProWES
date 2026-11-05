#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map/boundary
 * 
 * This class manages the game map dimensions and provides
 * functionality for drawing the map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the game map (default: 20)
     * @param height The height of the game map (default: 20)
     */
    Map(int width = 20, int height = 20);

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

    /**
     * @brief Draw the map boundaries
     * 
     * This method prints the map boundaries to the console.
     * In a real implementation, this might interface with a graphics system.
     */
    void draw() const;

    /**
     * @brief Check if a given position is within the map boundaries
     * 
     * @param position The position to check (x, y)
     * @return true if the position is within the map boundaries
     * @return false if the position is outside the map boundaries
     */
    bool isWithinBounds(std::pair<int, int> position) const;

private:
    int width_;   ///< The width of the game map
    int height_;  ///< The height of the game map
};

#endif // MAP_H