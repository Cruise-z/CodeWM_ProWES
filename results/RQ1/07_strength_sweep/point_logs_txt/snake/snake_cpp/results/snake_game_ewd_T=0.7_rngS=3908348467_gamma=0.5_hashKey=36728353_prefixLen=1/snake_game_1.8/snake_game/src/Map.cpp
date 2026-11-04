#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height) : width_(width), height_(height) {
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * @param position Position to check
 * @return True if position is valid, false otherwise
 */
bool Map::IsValidPosition(const Position& position) const {
    return (position.x >= 0 && position.x < width_ && 
            position.y >= 0 && position.y < height_);
}

/**
 * @brief Gets the width of the map.
 * @return Width of the map
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * @return Height of the map
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Draws the map boundaries.
 */
void Map::Draw() const {
    // Simple ASCII representation of the map boundaries
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
    
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl;
    }
    
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "-";
    }
    std::cout << "+" << std::endl;
}