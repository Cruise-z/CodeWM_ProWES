#include "Map.h"

Map::Map(uint16_t width, uint16_t height)
    : width_(width),
      height_(height) {
}

uint16_t Map::getWidth() const {
    return width_;
}

uint16_t Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const Position& position) const {
    return (position.x >= 0 && position.x < static_cast<int16_t>(width_) &&
            position.y >= 0 && position.y < static_cast<int16_t>(height_));
}

bool Map::isOccupied(const Position& position) const {
    // For a basic implementation, we assume the map doesn't track
    // occupied positions directly. This could be expanded in a full implementation.
    // For now, always return false as a placeholder.
    return false;
}