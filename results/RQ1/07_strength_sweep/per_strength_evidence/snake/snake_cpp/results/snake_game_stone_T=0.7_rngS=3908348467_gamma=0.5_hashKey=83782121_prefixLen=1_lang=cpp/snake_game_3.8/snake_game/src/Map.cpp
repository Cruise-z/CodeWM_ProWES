#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * 
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height)
    : width_(width), height_(height) {
}

/**
 * @brief Destroy the Map object
 */
Map::~Map() = default;

/**
 * @brief Get the width of the map
 * 
 * @return int Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * 
 * @return int Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draw the game map
 * 
 * This method handles the rendering of the game map.
 * Implementation depends on the rendering system (terminal, graphics, etc.)
 */
void Map::draw() const {
    // Draw top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+\n";
    
    // Draw middle rows
    for (int i = 0; i < height_; ++i) {
        std::cout << "|";
        for (int j = 0; j < width_; ++j) {
            std::cout << " ";
        }
        std::cout << "|\n";
    }
    
    // Draw bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+\n";
}