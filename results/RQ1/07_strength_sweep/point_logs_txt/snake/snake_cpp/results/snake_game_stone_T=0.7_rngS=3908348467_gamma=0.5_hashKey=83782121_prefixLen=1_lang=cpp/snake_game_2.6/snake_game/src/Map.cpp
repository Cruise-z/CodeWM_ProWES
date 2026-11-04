#include "Map.h"

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width The width of the map (default: 20).
 * @param height The height of the map (default: 20).
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map.
 */
int Map::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map.
 */
int Map::getHeight() const {
    return height_;
}

/**
 * @brief Checks if the given coordinates are within the map boundaries.
 * 
 * @param x The x coordinate to check.
 * @param y The y coordinate to check.
 * @return true if the coordinates are within the map, false otherwise.
 */
bool Map::isInBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

/**
 * @brief Draws the map (placeholder for rendering functionality).
 * 
 * This method could be extended to render the map visually,
 * but for now it serves as a placeholder for potential future implementation.
 */
void Map::draw() const {
    // Placeholder implementation - in a real game this would render the map
    // For now, we just print a simple representation
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
                std::cout << "#";  // Border
            } else {
                std::cout << " ";  // Empty space
            }
        }
        std::cout << "\n";
    }
}