#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance.
 * 
 * @param width The width of the game map (default: 20).
 * @param height The height of the game map (default: 20).
 */
Map::Map(int width, int height)
    : width_(width)
    , height_(height) {
}

/**
 * @brief Draws the game map.
 * 
 * This method outputs the current state of the map to the console.
 * In a more advanced implementation, this could render to a graphics context.
 */
void Map::draw() const {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Draw map contents
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";  // Empty space for now
        }
        std::cout << "#\n";  // Right border
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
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
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param x The x coordinate to check.
 * @param y The y coordinate to check.
 * @return True if the position is within the map, false otherwise.
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}