#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food()
    : position_{0, 0},
      is_available_(false),
      rng_(std::random_device{}()),
      x_dist_(0, 19),  // Default map size is 20x20
      y_dist_(0, 19) {
    // Initialize with a random seed
    rng_.seed(std::random_device{}());
}

Position Food::generate() {
    // Generate a new random position for the food
    position_.x = x_dist_(rng_);
    position_.y = y_dist_(rng_);
    is_available_ = true;
    return position_;
}

bool Food::consume() {
    if (!is_available_) {
        return false;
    }
    
    is_available_ = false;
    return true;
}

Position Food::get_position() const {
    if (!is_available_) {
        throw std::runtime_error("No food is currently available");
    }
    return position_;
}

bool Food::is_available() const {
    return is_available_;
}