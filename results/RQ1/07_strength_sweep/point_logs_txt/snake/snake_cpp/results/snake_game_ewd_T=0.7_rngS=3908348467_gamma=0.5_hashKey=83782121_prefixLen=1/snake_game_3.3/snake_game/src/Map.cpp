#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a map with standard width and height suitable for gameplay.
 */
Map::Map() : width_(DEFAULT_WIDTH), height_(DEFAULT_HEIGHT) {
    // Initialize map with default dimensions
}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(int width, int height) : width_(width), height_(height) {
    // Validate dimensions
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

/**
 * @brief Draws the current state of the map.
 * 
 * Renders the map to the screen or output device, showing all relevant elements
 * such as the snake, food, and boundaries.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
    std::cout << "Boundary: ";
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "#" << std::endl;
    }
    
    std::cout << "Boundary: ";
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in cells.
 */
int Map::get_width() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in cells.
 */
int Map::get_height() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A pair representing x and y coordinates to check.
 * @return True if the position is inside the map, false otherwise.
 */
bool Map::is_within_boundaries(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Checks if a given position collides with the map boundary.
 * 
 * @param position A pair representing x and y coordinates to check.
 * @return True if the position is outside the map boundaries, false otherwise.
 */
bool Map::is_boundary_collision(const std::pair<int, int>& position) const {
    return !is_within_boundaries(position);
}