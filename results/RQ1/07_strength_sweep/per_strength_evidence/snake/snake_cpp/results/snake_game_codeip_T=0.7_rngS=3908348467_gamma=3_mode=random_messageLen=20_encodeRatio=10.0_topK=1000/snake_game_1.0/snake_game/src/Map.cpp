#include "Map.h"
#include <stdexcept>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

bool Map::isValidPosition(std::pair<int, int> position) const {
    int x = position.first;
    int y = position.second;
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

std::pair<int, int> Map::getDimensions() const {
    return std::make_pair(width_, height_);
}

void Map::draw() const {
    // Placeholder for drawing functionality
    // In a real implementation, this would render the map
}