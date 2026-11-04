#include "Map.h"
#include <stdexcept>

/**
 * @brief Construct a new Map object
 * 
 * Initializes the game map with specified width and height.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Map::Map(int width, int height) 
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Destroy the Map object
 */
Map::~Map() = default;

/**
 * @brief Check if a position is within the map boundaries
 * 
 * Validates whether the given position lies within the valid
 * game area defined by the map dimensions.
 * 
 * @param position The position to validate
 * @return true If the position is within boundaries
 * @return false If the position is outside boundaries
 */
bool Map::is_valid_position(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Get the width of the map
 * 
 * @return int The width of the game map
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * 
 * @return int The height of the game map
 */
int Map::get_height() const {
    return height_;
}