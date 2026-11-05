#include "Map.h"
#include <iostream>

// Default constructor initializes map with specified width and height
Map::Map(uint16_t width, uint16_t height)
    : width_(width),
      height_(height) {}

/**
 * Gets the width of the map
 * @return The width of the map
 */
uint16_t Map::getWidth() const {
    return width_;
}

/**
 * Gets the height of the map
 * @return The height of the map
 */
uint16_t Map::getHeight() const {
    return height_;
}

/**
 * Checks if a given position is within the bounds of the map
 * @param position The position to check
 * @return True if the position is within bounds, false otherwise
 */
bool Map::isWithinBounds(const Position& position) const {
    return (position.x >= 0 && position.x < static_cast<int16_t>(width_) &&
            position.y >= 0 && position.y < static_cast<int16_t>(height_));
}

/**
 * Checks if a given position is occupied by the snake or food
 * @param position The position to check
 * @return True if the position is occupied, false otherwise
 */
bool Map::isOccupied(const Position& position) const {
    // This is a placeholder implementation
    // In a full implementation, this would check if the position
    // is occupied by the snake's body or food
    return false;
}