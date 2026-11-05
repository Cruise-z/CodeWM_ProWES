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

bool Map::isValidPosition(const Position& pos) const {
    return (pos.x >= 0 && pos.x < static_cast<int16_t>(width_) &&
            pos.y >= 0 && pos.y < static_cast<int16_t>(height_));
}

void Map::draw() const {
    // Placeholder for rendering logic
    // In a real implementation, this would draw the map to console or graphics
}