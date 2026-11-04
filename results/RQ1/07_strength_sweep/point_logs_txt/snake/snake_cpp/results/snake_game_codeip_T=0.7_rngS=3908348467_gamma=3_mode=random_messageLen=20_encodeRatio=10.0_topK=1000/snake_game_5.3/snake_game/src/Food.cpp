#include "Food.h"
#include <random>

Food::Food(const Map& map)
    : position_{0, 0},
      is_active_(false),
      map_(map) {
    // Food is initially inactive
    is_active_ = false;
}

Position Food::generate() {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, map_.get_width() - 1);
    static std::uniform_int_distribution<> dis_y(0, map_.get_height() - 1);
    
    // Generate a random valid position
    Position new_position;
    do {
        new_position = {dis_x(gen), dis_y(gen)};
    } while (map_.is_snake_position(new_position) || 
             map_.is_food_position(new_position));
    
    // Set the food position and activate it
    position_ = new_position;
    is_active_ = true;
    
    return position_;
}

bool Food::consume() {
    if (is_active_) {
        is_active_ = false;
        return true;
    }
    return false;
}

Position Food::get_position() const {
    return position_;
}

bool Food::is_active() const {
    return is_active_;
}