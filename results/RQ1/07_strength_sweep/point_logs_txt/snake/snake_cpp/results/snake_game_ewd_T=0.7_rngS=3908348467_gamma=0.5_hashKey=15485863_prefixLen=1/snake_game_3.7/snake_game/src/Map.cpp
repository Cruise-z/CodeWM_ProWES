#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object
 * 
 * @param width Width of the game map
 * @param height Height of the game map
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Get the width of the game map
 * 
 * @return int Width of the map
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the game map
 * 
 * @return int Height of the map
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Check if a given position is within the map boundaries
 * 
 * @param position Position to check
 * @return true if position is within map boundaries
 * @return false if position is outside map boundaries
 */
bool Map::isInBounds(const std::pair<int, int>& position) const {
    int x = position.first;
    int y = position.second;
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Draw the game map
 * 
 * This method provides a way to visualize the game map.
 * Implementation may vary based on the rendering system used.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Draw borders
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}