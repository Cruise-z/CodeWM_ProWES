#include "Map.h"
#include <iostream>

Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
    // Validate dimensions
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}

bool Map::is_inside(const Position& position) const {
    return position.x >= 0 && position.x < width_ && 
           position.y >= 0 && position.y < height_;
}

void Map::draw() const {
    // Simple ASCII representation of the map
    // In a real implementation, this might be replaced with actual rendering
    std::cout << "Map " << width_ << "x" << height_ << ":\n";
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            std::cout << '.';
        }
        std::cout << '\n';
    }
}