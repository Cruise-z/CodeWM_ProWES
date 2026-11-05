#include "Map.h"
#include <iostream>

Map::Map() : width_(kWidth), height_(kHeight) {}

void Map::Draw() const {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print a border around the map
            if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}

bool Map::IsValidPosition(const Position& pos) const {
    return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}

int Map::GetWidth() const {
    return width_;
}

int Map::GetHeight() const {
    return height_;
}