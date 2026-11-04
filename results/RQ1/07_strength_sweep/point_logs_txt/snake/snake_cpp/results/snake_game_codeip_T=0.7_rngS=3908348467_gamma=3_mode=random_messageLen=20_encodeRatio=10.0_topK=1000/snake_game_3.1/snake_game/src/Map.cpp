#include "Map.h"
#include <stdexcept>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

Map::~Map() = default;

bool Map::is_valid_position(const Position& pos) const {
    return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}