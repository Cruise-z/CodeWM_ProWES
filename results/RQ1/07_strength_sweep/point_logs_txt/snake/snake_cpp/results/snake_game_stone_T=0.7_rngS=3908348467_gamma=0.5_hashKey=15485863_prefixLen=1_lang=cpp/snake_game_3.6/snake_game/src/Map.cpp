#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the map with specified dimensions
    // Default values are 20x20 if not provided
}

int Map::getWidth() const {
    // Return the width of the game map
    return width_;
}

int Map::getHeight() const {
    // Return the height of the game map
    return height_;
}

bool Map::isInBounds(const std::pair<int, int>& point) const {
    // Check if the given point is within the map boundaries
    // The point is considered within bounds if:
    // - x-coordinate is >= 0 and < width_
    // - y-coordinate is >= 0 and < height_
    return (point.first >= 0 && point.first < width_ && 
            point.second >= 0 && point.second < height_);
}

void Map::draw() const {
    // Draw the game map
    // In a headless environment, this can be a no-op
    // For console-based rendering, we could print a simple representation
    
    // For now, we'll provide a simple visual representation
    // This is a placeholder for actual rendering logic
    
    // Print top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Print middle rows
    for (int i = 0; i < height_; ++i) {
        std::cout << "|";
        for (int j = 0; j < width_; ++j) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    // Print bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}