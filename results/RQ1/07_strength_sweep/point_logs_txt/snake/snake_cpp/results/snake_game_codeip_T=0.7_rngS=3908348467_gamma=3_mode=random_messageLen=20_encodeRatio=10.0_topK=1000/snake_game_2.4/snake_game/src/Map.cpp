#include "Map.h"
#include <stdexcept>

Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}

bool Map::is_valid_position(const Position& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}