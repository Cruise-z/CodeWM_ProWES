#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0},
      consumed_(true) {  // Start as consumed so it gets generated on first use
}

void Food::generate(int map_width, int map_height) {
    // Ensure valid map dimensions
    if (map_width <= 0 || map_height <= 0) {
        return;
    }
    
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    // Generate random position within map bounds
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Mark as not consumed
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