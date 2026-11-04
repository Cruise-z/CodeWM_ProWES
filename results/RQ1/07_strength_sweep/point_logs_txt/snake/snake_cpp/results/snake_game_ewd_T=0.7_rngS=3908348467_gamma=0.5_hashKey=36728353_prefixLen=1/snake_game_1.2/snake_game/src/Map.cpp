#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const std::pair<int, int>& point) const {
    return (point.first >= 0 && point.first < width_ && 
            point.second >= 0 && point.second < height_);
}

void Map::draw() const {
    // Create a simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << "\n";
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        std::cout << "|\n";  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << "\n";
}