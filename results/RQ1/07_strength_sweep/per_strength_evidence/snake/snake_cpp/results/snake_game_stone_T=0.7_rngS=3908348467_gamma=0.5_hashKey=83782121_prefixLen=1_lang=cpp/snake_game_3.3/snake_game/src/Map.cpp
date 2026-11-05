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
 * @return int The width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map
 * 
 * @return int The height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Draw the map boundaries
 * 
 * This method would typically output the map to console or
 * render it visually depending on the implementation.
 */
void Map::draw() const {
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle with sides
    for (int i = 0; i < height_; ++i) {
        std::cout << "#";
        for (int j = 0; j < width_; ++j) {
            std::cout << " ";
        }
        std::cout << "#" << std::endl;
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}