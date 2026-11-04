#include "Map.h"

/**
 * @brief Construct a new Map object
 * 
 * @param width The width of the game map (default: 20)
 * @param height The height of the game map (default: 20)
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Check if a given position is valid (within map boundaries)
 * 
 * @param x The x coordinate to check
 * @param y The y coordinate to check
 * @return true if the position is valid (within bounds)
 * @return false if the position is outside the map boundaries
 */
bool Map::isValidPosition(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Get the width of the game map
 * 
 * @return int The width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the game map
 * 
 * @return int The height of the map
 */
int Map::getHeight() const {
    return height_;
}