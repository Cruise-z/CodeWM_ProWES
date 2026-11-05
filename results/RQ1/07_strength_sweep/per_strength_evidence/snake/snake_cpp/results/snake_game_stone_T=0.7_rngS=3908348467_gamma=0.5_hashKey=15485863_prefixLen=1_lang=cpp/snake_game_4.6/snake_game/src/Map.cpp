#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map object with specified dimensions.
 * @param width Width of the map in cells.
 * @param height Height of the map in cells.
 */
Map::Map(int width, int height)
    : width_(width), height_(height) {}

/**
 * @brief Gets the width of the map.
 * @return Width in cells.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * @return Height in cells.
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * @param position Position to check as a pair of integers (x, y).
 * @return True if position is within map boundaries, false otherwise.
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Draws the map (placeholder for future implementation).
 * This method could be used to render the map to console or graphics.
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