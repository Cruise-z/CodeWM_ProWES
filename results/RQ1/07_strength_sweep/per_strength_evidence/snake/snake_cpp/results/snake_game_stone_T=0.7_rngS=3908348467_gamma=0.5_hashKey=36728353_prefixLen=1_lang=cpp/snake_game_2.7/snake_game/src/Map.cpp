#include "Map.h"
#include <iostream>

// Default constructor
Map::Map() : width_(10), height_(10) {}

// Constructor with dimensions
Map::Map(uint16_t width, uint16_t height) 
    : width_(width), 
      height_(height) {
    // Ensure dimensions are valid
    if (width == 0 || height == 0) {
        throw std::invalid_argument("Map dimensions must be greater than zero");
    }
}

// Get the width of the map
uint16_t Map::getWidth() const {
    return width_;
}

// Get the height of the map
uint16_t Map::getHeight() const {
    return height_;
}

// Check if a point is within the map boundaries
bool Map::isWithinBounds(const Point& point) const {
    return (point.x >= 0 && point.x < static_cast<int16_t>(width_) &&
            point.y >= 0 && point.y < static_cast<int16_t>(height_));
}

// Draw the map (placeholder for UI rendering)
void Map::draw() const {
    // Create a simple ASCII representation of the map
    for (uint16_t y = 0; y < height_; ++y) {
        for (uint16_t x = 0; x < width_; ++x) {
            // Print a border around the map
            if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}