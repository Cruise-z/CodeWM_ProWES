#include "Map.h"
#include <stdexcept>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}

void Map::draw() const {
    // Placeholder for rendering logic
    // In a real implementation, this would draw the map to console or graphics
}