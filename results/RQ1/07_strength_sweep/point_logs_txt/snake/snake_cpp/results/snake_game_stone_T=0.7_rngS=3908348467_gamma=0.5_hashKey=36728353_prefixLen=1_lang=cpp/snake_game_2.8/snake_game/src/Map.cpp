#include "Map.h"

/**
 * @brief Construct a new Map object.
 * 
 * @param width Width of the map in grid units
 * @param height Height of the map in grid units
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Get the width of the map.
 * 
 * @return int representing the map width
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map.
 * 
 * @return int representing the map height
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Check if a given position is within the map boundaries.
 * 
 * @param x X coordinate to check
 * @param y Y coordinate to check
 * @return true if position is within boundaries, false otherwise
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Check if a given point is within the map boundaries.
 * 
 * @param point Point to check
 * @return true if point is within boundaries, false otherwise
 */
bool Map::isInBounds(const Point& point) const {
    return isInBounds(point.x, point.y);
}