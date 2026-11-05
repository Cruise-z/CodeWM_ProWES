#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the game map (default: 20).
 * @param height Height of the game map (default: 20).
 */
Map::Map(int width, int height) : width_(width), height_(height) {
    // Validate map dimensions
    if (width_ <= 0 || height_ <= 0) {
        // Handle invalid dimensions by setting default values
        width_ = 20;
        height_ = 20;
    }
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position A pair representing the x and y coordinates to check.
 * @return True if the position is within the map, false otherwise.
 */
bool Map::isInBounds(std::pair<int, int> position) const {
    int x = position.first;
    int y = position.second;
    
    // Check if position is within the boundaries
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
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
    // This is a basic visualization for debugging purposes
    
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        
        for (int x = 0; x < width_; ++x) {
            // In a more complex implementation, this would check
            // what should be drawn at each position (snake, food, etc.)
            std::cout << " ";
        }
        
        std::cout << "|" << std::endl;  // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
}