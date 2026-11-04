#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize map with default width and height
}

void Map::Draw() const {
    // Create a simple representation of the map
    // In a real implementation, this would draw to console or render graphics
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print a simple grid representation
            std::cout << ".";
        }
        std::cout << std::endl;
    }
}

int Map::GetWidth() const {
    return width_;
}

int Map::GetHeight() const {
    return height_;
}

bool Map::IsWithinBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsWithinBounds(const Position& pos) const {
    return IsWithinBounds(pos.x, pos.y);
}