#include "Map.h"
#include <iostream>

Map::Map(int width, int height) 
    : width_(width),
      height_(height) {
}

int Map::GetWidth() const {
    return width_;
}

int Map::GetHeight() const {
    return height_;
}

bool Map::IsWithinBounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

void Map::Draw() const {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            std::cout << ".";
        }
        std::cout << "\n";
    }
}