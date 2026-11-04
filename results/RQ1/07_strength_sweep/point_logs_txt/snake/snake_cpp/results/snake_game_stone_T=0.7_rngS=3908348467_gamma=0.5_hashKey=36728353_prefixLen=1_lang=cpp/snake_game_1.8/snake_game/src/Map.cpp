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

bool Map::isInside(const Position& pos) const {
    return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}

void Map::draw() const {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print borders
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}