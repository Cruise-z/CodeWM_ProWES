#include "Map.h"
#include <iostream>
#include <vector>

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width)
    , height_(height) {
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

bool Map::isOccupiedBySnake(const Position& position, const std::vector<Position>& snake_segments) const {
    for (const auto& segment : snake_segments) {
        if (segment == position) {
            return true;
        }
    }
    return false;
}