#include "Map.h"
#include <iostream>
#include <vector>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with false values
    grid_.resize(height_);
    for (int i = 0; i < height_; ++i) {
        grid_[i].resize(width_, false);
    }
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isWithinBounds(const std::pair<int, int>& point) const {
    int x = point.first;
    int y = point.second;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::isSnakeOccupied(const std::pair<int, int>& point) const {
    if (!isWithinBounds(point)) {
        return true;  // Out of bounds means occupied
    }
    
    int x = point.first;
    int y = point.second;
    return grid_[y][x];  // Return whether that cell is occupied
}

void Map::draw() const {
    // Create a temporary grid for drawing
    std::vector<std::vector<char>> display_grid(height_, std::vector<char>(width_, ' '));
    
    // Mark snake positions
    // Note: In a full implementation, we'd have access to snake body positions
    // For now, we'll leave this as a placeholder
    
    // Mark food position
    // Note: In a full implementation, we'd have access to food position
    // For now, we'll leave this as a placeholder
    
    // Draw the border
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
                display_grid[i][j] = '#';  // Border character
            } else {
                display_grid[i][j] = ' ';  // Empty space
            }
        }
    }
    
    // Print the grid
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            std::cout << display_grid[i][j];
        }
        std::cout << std::endl;
    }
}