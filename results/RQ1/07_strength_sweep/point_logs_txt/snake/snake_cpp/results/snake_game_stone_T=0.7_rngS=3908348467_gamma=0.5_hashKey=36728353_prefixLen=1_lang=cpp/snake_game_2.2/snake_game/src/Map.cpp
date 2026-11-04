#include "Map.h"
#include <iostream>

Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
    // Validate map dimensions
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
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
    // Simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}