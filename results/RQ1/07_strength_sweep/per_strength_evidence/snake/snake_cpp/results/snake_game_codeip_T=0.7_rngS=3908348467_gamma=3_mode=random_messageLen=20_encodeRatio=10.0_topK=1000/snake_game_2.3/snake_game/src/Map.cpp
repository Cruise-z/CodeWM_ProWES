#include "Map.h"
#include <stdexcept>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}

bool Map::is_valid_position(const Position& pos) const {
    return pos.first >= 0 && pos.first < width_ && 
           pos.second >= 0 && pos.second < height_;
}

bool Map::is_snake_position(const Position& pos) const {
    // This method is currently a placeholder
    // In a full implementation, this would check if the position is occupied by the snake
    return false;
}

bool Map::is_food_position(const Position& pos) const {
    // This method is currently a placeholder
    // In a full implementation, this would check if the position is occupied by food
    return false;
}