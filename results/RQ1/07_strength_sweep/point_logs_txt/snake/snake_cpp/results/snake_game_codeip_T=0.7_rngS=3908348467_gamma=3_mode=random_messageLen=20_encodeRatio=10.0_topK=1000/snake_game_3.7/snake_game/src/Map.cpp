#include "Map.h"
#include <iostream>

Map::Map(int32_t width, int32_t height) 
    : width_(width), height_(height) {
    // Validate dimensions
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

int32_t Map::get_width() const {
    return width_;
}

int32_t Map::get_height() const {
    return height_;
}

bool Map::is_within_bounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}