#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * 
 * @param width Width of the game map
 * @param height Height of the game map
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Get the width of the game map
 * @return Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the game map
 * @return Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Check if a position is within the map boundaries
 * 
 * @param x X coordinate to check
 * @param y Y coordinate to check
 * @return True if position is within boundaries, false otherwise
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Draw the game map
 * 
 * This method outputs the current state of the game map to the console.
 * It shows the boundaries and any game elements present on the map.
 */
void Map::draw() const {
    // Draw top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    // Draw map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    // Draw bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}