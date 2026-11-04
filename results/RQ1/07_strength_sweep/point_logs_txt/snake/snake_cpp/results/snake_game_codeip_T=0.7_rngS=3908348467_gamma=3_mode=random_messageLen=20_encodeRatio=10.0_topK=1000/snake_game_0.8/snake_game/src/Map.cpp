#include "Map.h"
#include <iostream>

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < width_ &&
            position.y >= 0 && position.y < height_);
}