#include "Map.h"

Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width),
      height_(height) {}

std::uint32_t Map::getWidth() const {
    return width_;
}

std::uint32_t Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(std::int32_t x, std::int32_t y) const {
    return x >= 0 && x < static_cast<std::int32_t>(width_) && 
           y >= 0 && y < static_cast<std::int32_t>(height_);
}

bool Map::isValidPosition(const Position& pos) const {
    return isValidPosition(pos.x, pos.y);
}