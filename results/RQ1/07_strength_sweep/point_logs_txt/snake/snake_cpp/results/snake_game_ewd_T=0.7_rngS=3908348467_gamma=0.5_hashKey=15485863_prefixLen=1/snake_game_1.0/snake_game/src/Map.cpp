#include "Map.h"
#include <iostream>
#include <algorithm>

Map::Map() : grid_(HEIGHT, std::vector<char>(WIDTH, ' ')) {}

void Map::Draw() const {
    // Draw top border
    for (int i = 0; i < WIDTH + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw middle part with content
    for (int y = 0; y < HEIGHT; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < WIDTH; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Draw bottom border
    for (int i = 0; i < WIDTH + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

bool Map::IsInside(const Position& position) const {
    return position.x >= 0 && position.x < WIDTH && position.y >= 0 && position.y < HEIGHT;
}

bool Map::IsOccupied(const Position& position) const {
    // Check if position is within bounds
    if (!IsInside(position)) {
        return true;  // Out of bounds is considered occupied
    }
    
    // Check if position is occupied by snake (simplified - in a full implementation
    // we'd need to pass snake data to this function)
    // For now, we just return false as a placeholder
    // In a real implementation, we'd check against snake body positions
    return false;
}

int Map::GetWidth() const {
    return WIDTH;
}

int Map::GetHeight() const {
    return HEIGHT;
}