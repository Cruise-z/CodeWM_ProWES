#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map in cells.
 * @param height The height of the map in cells.
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check as a pair of integers (x, y).
 * @return true if the position is within the map, false otherwise.
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map in cells.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map in cells.
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method is responsible for rendering the map, including boundaries
 * and any game elements like the snake and food.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    std::cout << "Map dimensions: " << width_ << " x " << height_ << std::endl;
    
    // In a more complex implementation, this would draw the actual game elements
    // For now, we just show the map dimensions
    std::cout << "Drawing map..." << std::endl;
}