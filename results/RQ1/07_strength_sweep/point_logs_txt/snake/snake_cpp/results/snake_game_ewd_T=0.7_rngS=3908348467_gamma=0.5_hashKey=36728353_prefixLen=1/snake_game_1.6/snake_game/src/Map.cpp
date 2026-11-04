#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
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
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
    
    // Draw middle rows
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "|" << std::endl;  // Right border
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
}