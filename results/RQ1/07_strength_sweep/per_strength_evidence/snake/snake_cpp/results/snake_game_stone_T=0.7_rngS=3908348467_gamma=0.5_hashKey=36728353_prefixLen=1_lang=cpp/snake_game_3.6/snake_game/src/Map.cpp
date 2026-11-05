#include "Map.h"
#include <iostream>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with empty cells
    grid_.resize(height_, std::vector<char>(width_, '.'));
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(const Point& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

bool Map::isOnBoundary(const Point& position) const {
    return (position.x == 0 || position.x == width_ - 1 || 
            position.y == 0 || position.y == height_ - 1);
}

void Map::draw() const {
    // Print top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Print map contents
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Print bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}