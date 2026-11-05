#include "Map.h"
#include <iostream>

Map::Map() {
    // Initialize the grid with empty spaces
    grid_.resize(kHeight, std::vector<char>(kWidth, ' '));
}

bool Map::IsValidPosition(const Position& position) const {
    return position.x >= 0 && position.x < kWidth && 
           position.y >= 0 && position.y < kHeight;
}

void Map::Draw() const {
    // Clear the console (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the top border
    for (int i = 0; i < kWidth + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw the map content
    for (int y = 0; y < kHeight; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < kWidth; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "#" << std::endl;  // Right border
    }
    
    // Draw the bottom border
    for (int i = 0; i < kWidth + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}