#include "Map.h"
#include <iostream>

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

/**
 * @brief Gets the width of the game map.
 * @return The width as an integer.
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the game map.
 * @return The height as an integer.
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a given position is within the map boundaries.
 * @param x The x-coordinate to check.
 * @param y The y-coordinate to check.
 * @return True if the position is within the map, false otherwise.
 */
bool Map::IsWithinBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Draws the game map (placeholder for UI rendering).
 */
void Map::Draw() const {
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