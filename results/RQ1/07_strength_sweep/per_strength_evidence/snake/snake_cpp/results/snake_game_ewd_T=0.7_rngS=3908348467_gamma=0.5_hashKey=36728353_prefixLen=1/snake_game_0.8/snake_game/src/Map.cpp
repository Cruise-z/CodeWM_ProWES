#include "Map.h"

/**
 * @brief Constructs a new Map instance.
 * 
 * Initializes the map with default dimensions.
 */
Map::Map()
    : width_(default_width_),
      height_(default_height_) {
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The coordinates to check.
 * @return True if the position is within the map, false otherwise.
 */
bool Map::isInBounds(std::pair<int, int> position) const {
    int x = position.first;
    int y = position.second;
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the game map.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the game map.
 */
int Map::getHeight() const {
    return height_;
}