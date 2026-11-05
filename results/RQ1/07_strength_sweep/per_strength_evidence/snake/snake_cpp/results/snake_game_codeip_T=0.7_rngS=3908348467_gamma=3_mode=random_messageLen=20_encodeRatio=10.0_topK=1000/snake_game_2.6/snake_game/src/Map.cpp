#include "Map.h"
#include <stdexcept>

Map::Map(uint32_t width, uint32_t height)
    : width_(width),
      height_(height) {
    if (width_ == 0 || height_ == 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

bool Map::is_valid_position(const Position& pos) const {
    return (pos.x >= 0 && pos.x < static_cast<int32_t>(width_) &&
            pos.y >= 0 && pos.y < static_cast<int32_t>(height_));
}

uint32_t Map::get_width() const {
    return width_;
}

uint32_t Map::get_height() const {
    return height_;
}