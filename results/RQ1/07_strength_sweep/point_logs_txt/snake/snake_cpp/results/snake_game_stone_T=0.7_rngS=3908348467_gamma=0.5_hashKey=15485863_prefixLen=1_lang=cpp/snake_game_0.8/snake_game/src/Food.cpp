#include "Food.h"
#include <algorithm>
#include <functional>

Food::Food() 
    : position_({-1, -1}), 
      exists_(false) {}

void Food::generate(int map_width, int map_height, const std::vector<Point>& snake_positions) {
    if (map_width <= 0 || map_height <= 0) {
        exists_ = false;
        return;
    }
    
    // Create a set of occupied positions for efficient lookup
    std::set<Point> occupied_positions(snake_positions.begin(), snake_positions.end());
    
    // Generate a random position until we find an unoccupied one
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> width_dist(0, map_width - 1);
    std::uniform_int_distribution<> height_dist(0, map_height - 1);
    
    Point new_position;
    bool valid_position = false;
    
    // Try up to 100 times to find a valid position
    for (int attempts = 0; attempts < 100 && !valid_position; ++attempts) {
        new_position = {width_dist(gen), height_dist(gen)};
        valid_position = (occupied_positions.find(new_position) == occupied_positions.end());
    }
    
    // If we found a valid position, set it; otherwise, mark as not existing
    if (valid_position) {
        position_ = new_position;
        exists_ = true;
    } else {
        exists_ = false;
    }
}

bool Food::consume() {
    if (exists_) {
        exists_ = false;
        return true;
    }
    return false;
}

Point Food::getPosition() const {
    return exists_ ? position_ : Point(-1, -1);
}

bool Food::exists() const {
    return exists_;
}