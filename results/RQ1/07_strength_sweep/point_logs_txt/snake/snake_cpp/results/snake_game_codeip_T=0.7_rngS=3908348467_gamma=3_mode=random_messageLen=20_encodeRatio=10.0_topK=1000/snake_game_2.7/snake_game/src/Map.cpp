#include "Map.h"
#include <stdexcept>

Map::Map(uint32_t width, uint32_t height)
    : width_(width),
      height_(height) {
    if (width_ == 0 || height_ == 0) {
        throw std::invalid_argument("Map width and height must be greater than zero");
    }
}

uint32_t Map::get_width() const {
    return width_;
}

uint32_t Map::get_height() const {
    return height_;
}

bool Map::is_valid_position(const Position& pos) const {
    return (pos.x >= 0 && pos.x < static_cast<int32_t>(width_) &&
            pos.y >= 0 && pos.y < static_cast<int32_t>(height_));
}

bool Map::is_occupied(const Position& pos) const {
    // This method would typically check if the position is occupied by
    // the snake or food, but since we don't have direct access to them
    // in this class, we just return false for now
    // In a more complete implementation, this would check against
    // the current snake and food positions
    return false;
}