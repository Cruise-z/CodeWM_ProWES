#include "Map.h"

/**
 * @brief Construct a new Map object
 * 
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Get the width of the map
 * 
 * @return int The width in cells
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * 
 * @return int The height in cells
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draw the game map
 * 
 * This method would typically output the map to console or render it
 * using a graphics system. For this implementation, it's a placeholder.
 */
void Map::draw() const {
    // Placeholder implementation - in a real game this would draw the map
    // For now, we'll just print dimensions
    std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
}