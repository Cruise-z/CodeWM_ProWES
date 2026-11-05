#include "Map.h"
#include <stdexcept>

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width)
    , height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const Point& point) const {
    return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

bool Map::isOccupied(const Point& point) const {
    // This method is currently a placeholder as the Map class doesn't track
    // occupied positions directly. The occupation checking is typically done
    // in the Rules or Game classes when interacting with the Snake.
    // For a complete implementation, this would need to receive information
    // about snake positions.
    return false;
}