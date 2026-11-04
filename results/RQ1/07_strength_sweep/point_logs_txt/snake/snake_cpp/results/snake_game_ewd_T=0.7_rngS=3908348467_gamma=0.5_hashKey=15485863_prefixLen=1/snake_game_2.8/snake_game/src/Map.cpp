#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height) : width_(width), height_(height) {
}

/**
 * @brief Get the width of the map
 * @return Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * @return Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draw the game map
 * 
 * This method outputs the current state of the map to the console.
 * It shows the boundaries and positions of the snake and food.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle rows
    for (int y = 0; y < height_; ++y) {
        std::cout << "#"; // Left border
        
        for (int x = 0; x < width_; ++x) {
            // For now, just draw empty space
            // In a more complete implementation, this would show snake and food positions
            std::cout << " ";
        }
        
        std::cout << "#" << std::endl; // Right border
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

/**
 * @brief Check if a position is within the map boundaries
 * @param pos Position to check
 * @return True if position is within map boundaries, false otherwise
 */
bool Map::isInBounds(const Position& pos) const {
    return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}