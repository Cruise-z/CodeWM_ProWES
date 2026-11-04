#include "Map.h"
#include <stdexcept>

Map::Map(uint16_t width, uint16_t height)
    : width_(width),
      height_(height) {
    if (width_ == 0 || height_ == 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

uint16_t Map::get_width() const {
    return width_;
}

uint16_t Map::get_height() const {
    return height_;
}

bool Map::is_within_bounds(Position pos) const {
    return (pos.x >= 0 && pos.x < static_cast<int16_t>(width_) &&
            pos.y >= 0 && pos.y < static_cast<int16_t>(height_));
}