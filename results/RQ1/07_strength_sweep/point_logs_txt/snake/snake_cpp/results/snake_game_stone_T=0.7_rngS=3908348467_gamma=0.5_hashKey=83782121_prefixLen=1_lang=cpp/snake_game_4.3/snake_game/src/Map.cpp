#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * 
 * @param width Width of the map in cells
 * @param height Height of the map in cells
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Get the width of the map
 * 
 * @return int The width in cells
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * 
 * @return int The height in cells
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draw the game map
 * 
 * This method would typically output the map to console or render it
 * using a graphics system. For this implementation, it's a placeholder.
 */
void Map::draw() const {
    // Simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map interior
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}