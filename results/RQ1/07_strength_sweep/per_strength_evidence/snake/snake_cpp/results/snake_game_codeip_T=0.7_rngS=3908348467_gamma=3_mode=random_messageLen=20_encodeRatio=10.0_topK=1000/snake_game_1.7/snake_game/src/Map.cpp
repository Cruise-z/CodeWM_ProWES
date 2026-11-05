#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    validateDimensions();
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const Position& pos) const {
    return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}

void Map::draw() const {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            std::cout << ".";
        }
        std::cout << "\n";
    }
}

Position Map::getTopLeftCorner() const {
    return Position(0, 0);
}

Position Map::getBottomRightCorner() const {
    return Position(width_ - 1, height_ - 1);
}

void Map::validateDimensions() const {
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}