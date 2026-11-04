#include "Map.h"
#include <iostream>
#include <vector>

const int Map::kDefaultWidth_ = 20;
const int Map::kDefaultHeight_ = 20;

Map::Map() : width_(kDefaultWidth_), height_(kDefaultHeight_) {}

Map::Map(int width, int height) : width_(width), height_(height) {}

void Map::draw() const {
    // Create a 2D vector to represent the map
    std::vector<std::vector<char>> display(height_, std::vector<char>(width_, ' '));
    
    // Draw the borders
    for (int i = 0; i < width_; ++i) {
        display[0][i] = '#';           // Top border
        display[height_ - 1][i] = '#'; // Bottom border
    }
    
    for (int i = 0; i < height_; ++i) {
        display[i][0] = '#';           // Left border
        display[i][width_ - 1] = '#';  // Right border
    }
    
    // Print the map
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            std::cout << display[i][j];
        }
        std::cout << '\n';
    }
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const Point& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

bool Map::isOnBorder(const Point& position) const {
    return (position.first == 0 || position.first == width_ - 1 ||
            position.second == 0 || position.second == height_ - 1);
}