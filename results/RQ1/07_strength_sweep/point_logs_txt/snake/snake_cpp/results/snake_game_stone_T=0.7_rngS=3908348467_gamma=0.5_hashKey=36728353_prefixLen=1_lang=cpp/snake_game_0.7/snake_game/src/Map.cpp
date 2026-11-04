#include "Map.h"

Map::Map(int width, int height) 
    : width_(width > 0 ? width : 10),
      height_(height > 0 ? height : 10) {}

int Map::GetWidth() const {
    return width_;
}

int Map::GetHeight() const {
    return height_;
}

bool Map::IsWithinBounds(int x, int y) const {
    return x >= 0 && x < width_ && y >= 0 && y < height_;
}

void Map::Draw() const {
    // Simple ASCII representation of the map
    // Top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|"; // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << " ";
        }
        std::cout << "|" << std::endl; // Right border
    }
    
    // Bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "-";
    }
    std::cout << std::endl;
}