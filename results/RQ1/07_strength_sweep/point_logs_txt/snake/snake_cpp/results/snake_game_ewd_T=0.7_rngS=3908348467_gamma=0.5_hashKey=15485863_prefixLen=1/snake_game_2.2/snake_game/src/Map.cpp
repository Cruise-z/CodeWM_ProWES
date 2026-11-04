#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * 
 * Initializes the game map with specified dimensions.
 * 
 * @param width Width of the game map
 * @param height Height of the game map
 */
Map::Map(std::int32_t width, std::int32_t height)
    : width_(width), height_(height) {
}

/**
 * @brief Get the width of the game map
 * 
 * @return Width of the map
 */
std::int32_t Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the game map
 * 
 * @return Height of the map
 */
std::int32_t Map::getHeight() const {
    return height_;
}

/**
 * @brief Check if a position is within the map boundaries
 * 
 * @param x X coordinate to check
 * @param y Y coordinate to check
 * @return true if position is within map boundaries, false otherwise
 */
bool Map::isInBounds(std::int32_t x, std::int32_t y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Draw the game map
 * 
 * This method renders the game map, typically for display purposes.
 * In a headless environment, this might be a no-op or log output.
 */
void Map::draw() const {
    // Create a simple text representation of the map
    // In a real implementation, this would involve actual rendering
    
    // Draw top border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
    
    // Draw map content
    for (std::int32_t y = 0; y < height_; ++y) {
        std::cout << "|";  // Left border
        
        for (std::int32_t x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        
        std::cout << "|" << std::endl;  // Right border
    }
    
    // Draw bottom border
    for (std::int32_t i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
}