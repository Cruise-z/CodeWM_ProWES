#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width), 
      height_(height) {
    // Initialize the grid with empty spaces
    grid_.resize(height_);
    for (int i = 0; i < height_; ++i) {
        grid_[i].resize(width_, '.');
    }
}

void Map::draw() const {
    // Draw the top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << '#';
    }
    std::cout << std::endl;
    
    // Draw the map content
    for (int y = 0; y < height_; ++y) {
        std::cout << '#';  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << '#';  // Right border
        std::cout << std::endl;
    }
    
    // Draw the bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << '#';
    }
    std::cout << std::endl;
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const Position& pos) const {
    return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}

bool Map::isSnakePosition(const Position& pos) const {
    // This is a simplified version - in a real implementation,
    // we would need to know the snake's current positions
    // For now, we just return false as a placeholder
    return false;
}

bool Map::isFoodPosition(const Position& pos) const {
    // This is a simplified version - in a real implementation,
    // we would need to know the food's current position
    // For now, we just return false as a placeholder
    return false;
}