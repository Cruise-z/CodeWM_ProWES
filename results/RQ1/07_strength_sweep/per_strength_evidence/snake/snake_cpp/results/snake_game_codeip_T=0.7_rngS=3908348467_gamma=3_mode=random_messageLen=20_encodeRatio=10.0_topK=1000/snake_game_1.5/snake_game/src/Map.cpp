#include "Map.h"
#include <iostream>

Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
}

bool Map::isValidPosition(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

void Map::draw() const {
    // Simple ASCII representation of the map
    // In a real implementation, this might be more sophisticated
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print border characters
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}