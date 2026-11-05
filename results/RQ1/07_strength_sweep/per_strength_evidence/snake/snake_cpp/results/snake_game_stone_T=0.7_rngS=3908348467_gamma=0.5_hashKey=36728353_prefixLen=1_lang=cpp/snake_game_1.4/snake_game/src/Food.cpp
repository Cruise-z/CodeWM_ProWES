#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food(const Map& map)
    : map_(map),
      consumed_(true),  // Start as consumed so it gets generated on first use
      rng_(std::random_device{}()),
      x_dist_(0, map.getWidth() - 1),
      y_dist_(0, map.getHeight() - 1) {
}

void Food::generate(const Map& map) {
    // Generate a new position for food that is not occupied by the snake
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that's valid
    while (!valid_position) {
        new_position = {x_dist_(rng_), y_dist_(rng_)};
        
        // Check if the position is valid (within bounds) and not occupied
        if (map.isValidPosition(new_position)) {
            valid_position = true;
        }
    }
    
    position_ = new_position;
    consumed_ = false;
}

void Food::consume() {
    consumed_ = true;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}