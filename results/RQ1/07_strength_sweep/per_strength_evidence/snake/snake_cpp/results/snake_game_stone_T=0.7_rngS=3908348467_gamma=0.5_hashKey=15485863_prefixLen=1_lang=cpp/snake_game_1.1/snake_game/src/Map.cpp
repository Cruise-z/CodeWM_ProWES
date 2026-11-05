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
    // Create a copy of the grid to draw
    std::vector<std::vector<char>> draw_grid = grid_;
    
    // In a real implementation, this would draw the snake and food
    // For now, we'll just display the grid with borders
    std::cout << "+" << std::string(kWidth, '-') << "+" << std::endl;
    
    for (int i = 0; i < kHeight; ++i) {
        std::cout << "|";
        for (int j = 0; j < kWidth; ++j) {
            std::cout << draw_grid[i][j];
        }
        std::cout << "|" << std::endl;
    }
    
    std::cout << "+" << std::string(kWidth, '-') << "+" << std::endl;
}