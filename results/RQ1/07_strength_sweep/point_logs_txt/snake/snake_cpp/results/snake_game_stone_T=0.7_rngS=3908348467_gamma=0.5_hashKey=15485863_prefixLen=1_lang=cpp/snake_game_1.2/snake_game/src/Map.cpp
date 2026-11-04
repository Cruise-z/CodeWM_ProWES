#include "Map.h"
#include <iostream>

Map::Map() {
    // Initialize the grid with empty spaces
    grid_.resize(kHeight, std::vector<char>(kWidth, ' '));
}

bool Map::IsValidPosition(const Position& position) const {
    // Check if position is within the map boundaries
    return (position.x >= 0 && position.x < kWidth && 
            position.y >= 0 && position.y < kHeight);
}

void Map::Draw() const {
    // Draw the top border
    for (int i = 0; i < kWidth + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw the map content with left and right borders
    for (int y = 0; y < kHeight; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < kWidth; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Draw the bottom border
    for (int i = 0; i < kWidth + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}