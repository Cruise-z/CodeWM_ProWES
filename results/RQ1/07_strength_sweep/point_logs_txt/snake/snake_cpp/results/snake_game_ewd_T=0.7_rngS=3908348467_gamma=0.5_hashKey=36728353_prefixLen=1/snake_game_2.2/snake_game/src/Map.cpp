#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map object with specified dimensions.
 * @param width Width of the map.
 * @param height Height of the map.
 */
Map::Map(uint16_t width, uint16_t height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Draws the game map.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    for (uint16_t y = 0; y < height_; ++y) {
        for (uint16_t x = 0; x < width_; ++x) {
            // Print borders
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
    std::cout << "\n";
}

/**
 * @brief Gets the width of the map.
 * @return Width of the map.
 */
uint16_t Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * @return Height of the map.
 */
uint16_t Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * @param x X coordinate to check.
 * @param y Y coordinate to check.
 * @return True if point is within boundaries, false otherwise.
 */
bool Map::isInBounds(int16_t x, int16_t y) const {
    return (x >= 0 && x < static_cast<int16_t>(width_) && 
            y >= 0 && y < static_cast<int16_t>(height_));
}

/**
 * @brief Checks if a given point is within the map boundaries.
 * @param point Point to check.
 * @return True if point is within boundaries, false otherwise.
 */
bool Map::isInBounds(const Point& point) const {
    return isInBounds(point.x, point.y);
}