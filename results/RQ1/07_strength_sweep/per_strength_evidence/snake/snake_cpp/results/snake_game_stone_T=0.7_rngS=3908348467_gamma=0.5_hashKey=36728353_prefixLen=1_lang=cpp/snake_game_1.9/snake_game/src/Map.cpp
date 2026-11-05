#include "Map.h"
#include <stdexcept>

Map::Map()
    : width_(10),
      height_(10) {
}

Map::Map(uint16_t width, uint16_t height)
    : width_(width),
      height_(height) {
    if (width == 0 || height == 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

uint16_t Map::getWidth() const {
    return width_;
}

uint16_t Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const Point& point) const {
    return (point.x >= 0 && point.x < static_cast<int16_t>(width_) &&
            point.y >= 0 && point.y < static_cast<int16_t>(height_));
}