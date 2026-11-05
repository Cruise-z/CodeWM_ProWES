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
    // Create a simple grid representation for demonstration
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // For a real implementation, this would draw the actual game state
            // Here we're just showing the boundaries
            if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
                std::cout << "#";  // Border
            } else {
                std::cout << ".";  // Empty space
            }
        }
        std::cout << "\n";
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A vector containing x and y coordinates to check.
 * @return True if the position is within bounds, false otherwise.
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
 * @param position A vector containing x and y coordinates to check.
 * @return True if the position collides with boundaries, false otherwise.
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