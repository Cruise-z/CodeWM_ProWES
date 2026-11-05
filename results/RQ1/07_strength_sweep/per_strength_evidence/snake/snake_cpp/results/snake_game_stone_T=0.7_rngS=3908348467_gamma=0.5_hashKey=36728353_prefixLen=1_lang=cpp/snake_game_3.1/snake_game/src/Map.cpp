#include "Map.h"

/**
 * @brief Construct a new Map object.
 * 
 * Initializes the map with specified width and height.
 * 
 * @param width The width of the map in grid units.
 * @param height The height of the map in grid units.
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Get the width of the map.
 * 
 * @return The width of the map.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map.
 * 
 * @return The height of the map.
 */
int Map::getHeight() const {
    return height_;
}