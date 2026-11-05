#include "Map.h"
#include <stdexcept>

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
    // Validate map dimensions
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

void Map::draw() const {
    // This is a placeholder implementation
    // In a real implementation, this would draw the map to the console or a graphics buffer
    // For now, we'll just print a simple representation
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}