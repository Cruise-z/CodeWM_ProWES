#include "Map.h"

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

bool Map::isValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

void Map::draw() const {
    // Placeholder for rendering functionality
    // In a real implementation, this would draw the map to console or graphics window
}