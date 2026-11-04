#include "Map.h"
#include <iostream>
#include <vector>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with false values (unoccupied)
    grid_.resize(height_, std::vector<bool>(width_, false));
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(const Position& pos) const {
    return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}

bool Map::isOccupied(const Position& pos) const {
    // Check if position is valid first
    if (!isValidPosition(pos)) {
        return true;  // Out of bounds is considered occupied
    }
    
    // Return the occupancy status from the grid
    return grid_[pos.y][pos.x];
}

void Map::draw() const {
    // Create a temporary grid for drawing
    std::vector<std::vector<char>> display_grid(height_, std::vector<char>(width_, '.')); 
    
    // Mark snake positions
    // Note: In a real implementation, we would have access to snake body positions
    // For now, this is a placeholder
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            if (isOccupied({x, y})) {
                display_grid[y][x] = 'S';  // Snake segment
            }
        }
    }
    
    // Draw the top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw the map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << display_grid[y][x];
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Draw the bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}