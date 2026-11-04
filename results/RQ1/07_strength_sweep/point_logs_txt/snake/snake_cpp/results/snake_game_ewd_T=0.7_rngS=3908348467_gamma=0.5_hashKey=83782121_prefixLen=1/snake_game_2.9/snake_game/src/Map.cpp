#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a game map with standard width and height.
 */
Map::Map()
    : width_(DEFAULT_WIDTH)
    , height_(DEFAULT_HEIGHT) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Draws the current game state on the map.
 * 
 * Renders the map with all game elements (snake, food) visible.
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
    
    // Draw corners
    grid[0][0] = '+';
    grid[0][width_ - 1] = '+';
    grid[height_ - 1][0] = '+';
    grid[height_ - 1][width_ - 1] = '+';
    
    // Print the grid
    for (const auto& row : grid) {
        for (char cell : row) {
            std::cout << cell;
        }
        std::cout << '\n';
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A vector containing the x and y coordinates to check.
 * @return True if the position is within the map, false otherwise.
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
 * @brief Checks if a given position collides with the map boundaries.
 * 
 * @param position A vector containing the x and y coordinates to check.
 * @return True if the position is outside the map boundaries, false otherwise.
 */
bool Map::is_boundary_collision(const std::vector<int>& position) const {
    if (position.size() < 2) {
        return true;
    }
    
    int x = position[0];
    int y = position[1];
    
    return (x < 0 || x >= width_ || y < 0 || y >= height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map in cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map in cells.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Gets the center position of the map.
 * 
 * @return A vector containing the x and y coordinates of the map center.
 */
std::vector<int> Map::get_center() const {
    return {width_ / 2, height_ / 2};
}