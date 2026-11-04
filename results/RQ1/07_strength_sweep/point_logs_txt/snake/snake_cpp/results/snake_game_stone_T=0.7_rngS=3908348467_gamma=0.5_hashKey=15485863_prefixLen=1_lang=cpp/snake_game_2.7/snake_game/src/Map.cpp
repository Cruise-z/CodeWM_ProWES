#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the game map (default: 20).
 * @param height Height of the game map (default: 20).
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A pair representing the x and y coordinates to check.
 * @return True if the position is within the map, false otherwise.
 */
bool Map::isInBounds(std::pair<int, int> position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

/**
 * @brief Gets the width of the game map.
 * 
 * @return The width of the map.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * 
 * @return The height of the map.
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method would typically output the map to the console or render it
 * to a graphics buffer. In this implementation, it's a placeholder.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}