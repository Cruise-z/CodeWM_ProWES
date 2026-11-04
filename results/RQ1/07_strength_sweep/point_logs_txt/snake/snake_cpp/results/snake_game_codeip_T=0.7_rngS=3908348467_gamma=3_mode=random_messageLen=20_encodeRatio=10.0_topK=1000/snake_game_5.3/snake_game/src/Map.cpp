#include "Map.h"
#include <algorithm>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize map with given dimensions
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}

bool Map::is_valid_position(const Position& pos) const {
    return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}

bool Map::is_snake_position(const Position& pos) const {
    // This is a placeholder implementation
    // In a full implementation, this would check if the position is occupied by the snake
    // For now, we'll assume no snake positions are occupied
    return false;
}

bool Map::is_food_position(const Position& pos) const {
    // This is a placeholder implementation
    // In a full implementation, this would check if the position is occupied by food
    // For now, we'll assume no food positions are occupied
    return false;
}