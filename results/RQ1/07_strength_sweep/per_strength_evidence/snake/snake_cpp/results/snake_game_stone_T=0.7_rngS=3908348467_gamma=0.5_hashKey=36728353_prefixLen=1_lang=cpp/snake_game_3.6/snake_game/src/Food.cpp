#include "Food.h"
#include <algorithm>

Food::Food()
    : position_{0, 0},
      rng_{std::random_device{}()} {
}

void Food::generate(const Map& map, const Snake& snake) {
    std::uniform_int_distribution<int> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<int> y_dist(0, map.getHeight() - 1);
    
    Point new_position;
    bool valid_position = false;
    
    // Keep generating until we find a position that is not occupied by the snake
    while (!valid_position) {
        new_position = Point{x_dist(rng_), y_dist(rng_)};
        valid_position = true;
        
        // Check if the new position is occupied by the snake
        if (snake.isAtPosition(new_position)) {
            valid_position = false;
        }
        
        // Check if the new position is on the boundary (optional, depending on game rules)
        if (map.isOnBoundary(new_position)) {
            // If boundary collision is not allowed, skip this position
            // Otherwise, this could be a valid position
        }
    }
    
    position_ = new_position;
}

Point Food::getPosition() const {
    return position_;
}

bool Food::isConsumed(const Snake& snake) const {
    return snake.isAtPosition(position_);
}

void Food::consume() {
    // Reset position to indicate food has been consumed
    // In a real implementation, this might involve generating a new food position
    position_ = Point{-1, -1}; // Mark as consumed with invalid coordinates
}