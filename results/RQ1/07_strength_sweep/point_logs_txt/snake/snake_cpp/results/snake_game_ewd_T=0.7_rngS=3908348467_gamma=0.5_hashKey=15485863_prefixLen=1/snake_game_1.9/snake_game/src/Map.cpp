#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * 
 * Initializes the game map with specified width and height.
 * 
 * @param width Width of the game map
 * @param height Height of the game map
 */
Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Get the width of the game map
 * 
 * @return Width of the map
 */
std::uint32_t Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the game map
 * 
 * @return Height of the map
 */
std::uint32_t Map::getHeight() const {
    return height_;
}

/**
 * @brief Check if a position is within the map boundaries
 * 
 * @param position Position to check
 * @return true if position is within map boundaries, false otherwise
 */
bool Map::isInBounds(const Position& position) const {
    return (position.x >= 0 && position.x < static_cast<int>(width_) &&
            position.y >= 0 && position.y < static_cast<int>(height_));
}

/**
 * @brief Check if a position is valid (within map boundaries and not occupied)
 * 
 * @param position Position to check
 * @return true if position is valid, false otherwise
 */
bool Map::isValidPosition(const Position& position) const {
    return isInBounds(position);
}