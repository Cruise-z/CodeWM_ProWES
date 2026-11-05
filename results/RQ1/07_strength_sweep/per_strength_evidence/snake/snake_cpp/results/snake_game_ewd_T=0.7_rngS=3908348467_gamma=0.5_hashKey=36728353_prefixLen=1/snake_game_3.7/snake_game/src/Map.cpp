#include "Map.h"

Map::Map(std::uint32_t width, std::uint32_t height)
    : width_(width),
      height_(height) {
}

std::uint32_t Map::getWidth() const {
    return width_;
}

std::uint32_t Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(int x, int y) const {
    return (x >= 0 && x < static_cast<int>(width_) && 
            y >= 0 && y < static_cast<int>(height_));
}

bool Map::isValidPosition(const struct Position& pos) const {
    return isValidPosition(pos.x, pos.y);
}