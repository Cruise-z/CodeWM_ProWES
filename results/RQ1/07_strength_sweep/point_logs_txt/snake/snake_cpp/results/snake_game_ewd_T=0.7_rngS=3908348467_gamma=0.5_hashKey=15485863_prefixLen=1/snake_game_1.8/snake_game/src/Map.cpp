#include "Map.h"
#include <iostream>

Map::Map(uint32_t width, uint32_t height)
    : width_(width),
      height_(height) {
}

uint32_t Map::getWidth() const {
    return width_;
}

uint32_t Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(int32_t x, int32_t y) const {
    return (x >= 0 && x < static_cast<int32_t>(width_) && 
            y >= 0 && y < static_cast<int32_t>(height_));
}

bool Map::isInBounds(const Position& position) const {
    return isInBounds(position.x, position.y);
}

void Map::draw() const {
    // Draw top border
    for (uint32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle rows
    for (uint32_t y = 0; y < height_; ++y) {
        std::cout << "#"; // Left border
        for (uint32_t x = 0; x < width_; ++x) {
            std::cout << " "; // Empty space inside
        }
        std::cout << "#" << std::endl; // Right border
    }
    
    // Draw bottom border
    for (uint32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}