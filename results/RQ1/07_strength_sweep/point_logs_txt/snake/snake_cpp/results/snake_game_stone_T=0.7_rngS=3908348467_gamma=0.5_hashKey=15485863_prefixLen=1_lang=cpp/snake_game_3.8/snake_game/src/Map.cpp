#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with empty spaces
    grid_.resize(height_, std::vector<char>(width_, ' '));
}

void Map::draw() const {
    // Draw the top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
    
    // Draw each row of the map
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "|" << std::endl;  // Right border
    }
    
    // Draw the bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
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
    // This is a placeholder implementation
    // In a real implementation, this would check if the position
    // corresponds to any segment of the snake
    return false;
}

bool Map::isFoodPosition(const Position& pos) const {
    // This is a placeholder implementation
    // In a real implementation, this would check if the position
    // corresponds to the food
    return false;
}