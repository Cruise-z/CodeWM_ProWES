#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and boundaries
 * 
 * This class manages the game map dimensions and provides functionality
 * for drawing the map and checking boundaries.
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
     * 
     * @return int Width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the game map
     * 
     * @return int Height of the map
     */
    int getHeight() const;

    /**
     * @brief Check if a given position is within the map boundaries
     * 
     * @param position Position to check
     * @return true if position is within map boundaries
     * @return false if position is outside map boundaries
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draw the game map
     * 
     * This method provides a way to visualize the game map.
     * Implementation may vary based on the rendering system used.
     */
    void draw() const;

private:
    // Width of the game map
    int width_;

    // Height of the game map
    int height_;
};

#endif // MAP_H