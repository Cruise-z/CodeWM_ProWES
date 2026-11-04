#include "Map.h"
#include <iostream>

Map::Map(std::size_t width, std::size_t height)
    : width_(width)
    , height_(height) {
    // Validate map dimensions
    if (width_ == 0 || height_ == 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

std::size_t Map::GetWidth() const {
    return width_;
}

std::size_t Map::GetHeight() const {
    return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
    // Check if point is within the map boundaries
    return (point.x >= 0 && point.x < static_cast<std::int32_t>(width_) &&
            point.y >= 0 && point.y < static_cast<std::int32_t>(height_));
}

void Map::Draw() const {
    // Simple ASCII representation of the map
    // In a real implementation, this would interface with a graphics library
    
    // Top border
    for (std::size_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (std::size_t y = 0; y < height_; ++y) {
        std::cout << "#"; // Left border
        for (std::size_t x = 0; x < width_; ++x) {
            std::cout << " "; // Empty space
        }
        std::cout << "#" << std::endl; // Right border
    }
    
    // Bottom border
    for (std::size_t i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}