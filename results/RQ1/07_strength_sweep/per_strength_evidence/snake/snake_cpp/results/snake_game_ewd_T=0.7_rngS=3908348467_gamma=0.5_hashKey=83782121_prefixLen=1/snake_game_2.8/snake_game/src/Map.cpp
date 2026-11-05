#include "Map.h"
#include <iostream>
#include <vector>

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a game map with standard width and height.
 */
Map::Map() 
    : width_(20)
    , height_(20)
    , obstacles_(20, std::vector<bool>(20, false)) {
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(int width, int height) 
    : width_(width)
    , height_(height)
    , obstacles_(height, std::vector<bool>(width, false)) {
}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map with all game elements (snake, food) visible.
 */
void Map::draw() const {
    // Create a grid representation for drawing
    std::vector<std::vector<char>> display_grid(height_, std::vector<char>(width_, ' '));
    
    // Mark obstacles
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            if (obstacles_[y][x]) {
                display_grid[y][x] = '#';
            }
        }
    }
    
    // Draw the grid
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            std::cout << display_grid[y][x];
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
 * @brief Checks if a given position is occupied by an obstacle.
 * 
 * @param position A vector containing the x and y coordinates to check.
 * @return True if the position is an obstacle, false otherwise.
 */
bool Map::is_obstacle(const std::vector<int>& position) const {
    if (position.size() < 2) {
        return false;
    }
    
    int x = position[0];
    int y = position[1];
    
    if (x < 0 || x >= width_ || y < 0 || y >= height_) {
        return false;
    }
    
    return obstacles_[y][x];
}