#include "Map.h"
#include <iostream>

const int Map::DEFAULT_WIDTH = 20;
const int Map::DEFAULT_HEIGHT = 20;

Map::Map() : width_(DEFAULT_WIDTH), height_(DEFAULT_HEIGHT) {}

Map::Map(int width, int height) : width_(width), height_(height) {}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

bool Map::isOutOfBounds(const std::pair<int, int>& position) const {
    return !isWithinBounds(position);
}

void Map::draw() const {
    // Simple ASCII representation of the map
    // In a real implementation, this could be more sophisticated
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print border
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
    std::cout << std::endl;
}