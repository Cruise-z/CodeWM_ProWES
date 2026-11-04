#include "Map.h"
#include <iostream>
#include <vector>

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a game map with predefined width and height dimensions.
 */
Map::Map()
    : width_(DEFAULT_WIDTH),
      height_(DEFAULT_HEIGHT) {
    // Initialize map with default dimensions
}

/**
 * @brief Draws the current game state on the map.
 * 
 * Renders the map with all game elements (snake, food) visible.
 * This method would typically be called during each frame of the game loop.
 */
void Map::draw() const {
    // Create a grid representation of the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Draw boundaries
    for (int i = 0; i < width_; ++i) {
        grid[0][i] = '-';
        grid[height_ - 1][i] = '-';
    }
    for (int i = 0; i < height_; ++i) {
        grid[i][0] = '|';
        grid[i][width_ - 1] = '|';
    }
    
    // Draw the grid
    for (const auto& row : grid) {
        for (char cell : row) {
            std::cout << cell;
        }
        std::cout << std::endl;
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A vector containing the x and y coordinates to check.
 * @return True if the position is within the map boundaries; false otherwise.
 */
bool Map::is_within_bounds(const std::vector<int>& position) const {
    if (position.size() < 2) {
        return false;
    }
    
    int x = position[0];
    int y = position[1];
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the game map in grid units.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the game map in grid units.
 */
int Map::get_height() const {
    return height_;
}