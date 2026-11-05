#include "Map.h"
#include <iostream>

Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width),
      height_(height) {}

std::uint32_t Map::getWidth() const {
    return width_;
}

std::uint32_t Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(const Position& pos) const {
    return (pos.x >= 0 && pos.x < static_cast<int>(width_) &&
            pos.y >= 0 && pos.y < static_cast<int>(height_));
}