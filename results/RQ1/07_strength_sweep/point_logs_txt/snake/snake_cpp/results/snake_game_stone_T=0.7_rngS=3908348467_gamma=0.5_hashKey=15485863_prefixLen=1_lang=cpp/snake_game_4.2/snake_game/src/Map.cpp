#include "Map.h"
#include <stdexcept>

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const Position& pos) const {
    return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}

void Map::draw() const {
    // Placeholder for UI rendering logic
    // In a real implementation, this would handle the actual drawing
    // of the game map to the screen or console
}