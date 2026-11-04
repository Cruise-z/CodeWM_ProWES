#include "Map.h"

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {
    // Constructor initializes map with default dimensions
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

void Map::draw() const {
    // Placeholder for drawing functionality
    // In a real implementation, this would render the map to the display
}