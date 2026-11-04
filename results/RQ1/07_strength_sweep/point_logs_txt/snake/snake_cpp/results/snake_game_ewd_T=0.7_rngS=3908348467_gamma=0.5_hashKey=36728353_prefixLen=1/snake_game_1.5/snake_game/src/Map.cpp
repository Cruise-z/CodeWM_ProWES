#include "Map.h"
#include <iostream>

// Constructor implementation
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
    // Initialize map with specified dimensions
}

// Get the width of the game map
int Map::getWidth() const {
    return width_;
}

// Get the height of the game map
int Map::getHeight() const {
    return height_;
}

// Check if a given position is within the map boundaries
bool Map::isValidPosition(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    
    // Check if position is within valid bounds
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

// Draw the current state of the map
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw map contents with left and right borders
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}