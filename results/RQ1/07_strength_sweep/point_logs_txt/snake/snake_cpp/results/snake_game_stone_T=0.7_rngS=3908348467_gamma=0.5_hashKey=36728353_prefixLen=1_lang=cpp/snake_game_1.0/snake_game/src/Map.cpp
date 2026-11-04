#include "Map.h"
#include <iostream>

Map::Map() : width_(20), height_(20) {}

Map::Map(int width, int height) : width_(width), height_(height) {}

void Map::draw() const {
    // In a headless environment, this could be a no-op or log the state
    // For now, we'll print a simple representation
    std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
}

bool Map::isInBounds(std::pair<int, int> position) const {
    int x = position.first;
    int y = position.second;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}