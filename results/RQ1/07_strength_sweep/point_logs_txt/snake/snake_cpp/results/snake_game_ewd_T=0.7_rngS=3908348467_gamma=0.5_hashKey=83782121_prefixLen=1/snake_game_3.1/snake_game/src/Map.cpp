#include "Map.h"
#include <iostream>
#include <vector>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * Creates a game map with the given width and height. The map is initialized
 * with default dimensions if none are provided.
 * 
 * @param width The width of the game map (default: 20)
 * @param height The height of the game map (default: 20)
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Validate dimensions
    if (width_ <= 0 || height_ <= 0) {
        width_ = DEFAULT_WIDTH;
        height_ = DEFAULT_HEIGHT;
    }
}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map to the console or output device, showing boundaries and
 * any game elements currently on the map.
 */
void Map::draw() const {
    // Create a grid representation of the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Draw the borders
    for (int i = 0; i < width_; ++i) {
        grid[0][i] = '#';           // Top border
        grid[height_ - 1][i] = '#'; // Bottom border
    }
    for (int i = 0; i < height_; ++i) {
        grid[i][0] = '#';           // Left border
        grid[i][width_ - 1] = '#';  // Right border
    }
    
    // Display the grid
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            std::cout << grid[i][j];
        }
        std::cout << '\n';
    }
    std::cout << '\n';
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map in grid units.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map in grid units.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * Validates whether a coordinate pair falls within the playable area
 * of the game map.
 * 
 * @param position A pair containing x and y coordinates to validate
 * @return True if the position is within bounds, false otherwise
 */
bool Map::is_within_bounds(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Checks if a given position is occupied by a wall.
 * 
 * Determines whether a specific coordinate represents a boundary wall
 * that cannot be traversed by the snake.
 * 
 * @param position A pair containing x and y coordinates to check
 * @return True if the position is a wall, false otherwise
 */
bool Map::is_wall(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    
    // Check if position is at the boundary
    return (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1);
}