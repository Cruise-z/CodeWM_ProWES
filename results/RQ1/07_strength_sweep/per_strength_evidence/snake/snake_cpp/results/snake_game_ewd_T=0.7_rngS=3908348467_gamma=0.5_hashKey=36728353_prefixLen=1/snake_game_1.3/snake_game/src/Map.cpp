#include "Map.h"

Map::Map(int width, int height)
    : width_(width),
      height_(height) {}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isValidPosition(std::pair<int, int> position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

void Map::draw() const {
    // Placeholder for drawing logic
    // In a real implementation, this would render the map
    // For now, we just print a simple representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print a simple grid representation
            if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
                // Border characters
                std::cout << "#";
            } else {
                // Empty space
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}