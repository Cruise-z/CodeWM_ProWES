#include "Map.h"
#include <iostream>
#include <iomanip>

Map::Map(int width, int height) 
    : width_(width), 
      height_(height) {
    // Validate dimensions
    if (width_ <= 0 || height_ <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}

bool Map::is_valid_coordinates(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::is_valid_position(const Position& pos) const {
    return is_valid_coordinates(pos.x, pos.y);
}

void Map::draw() const {
    // Create a simple grid representation
    std::cout << "Map " << width_ << "x" << height_ << ":" << std::endl;
    
    // Top border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "--";
    }
    std::cout << "+" << std::endl;
    
    // Map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "|";
        for (int x = 0; x < width_; ++x) {
            std::cout << "  ";
        }
        std::cout << "|" << std::endl;
    }
    
    // Bottom border
    std::cout << "+";
    for (int i = 0; i < width_; ++i) {
        std::cout << "--";
    }
    std::cout << "+" << std::endl;
}