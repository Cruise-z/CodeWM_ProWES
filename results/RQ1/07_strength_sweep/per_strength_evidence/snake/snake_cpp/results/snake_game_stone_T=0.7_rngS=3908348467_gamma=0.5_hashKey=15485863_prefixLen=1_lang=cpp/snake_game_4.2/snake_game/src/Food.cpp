#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food()
    : position_(0, 0),
      rng_(rd_()) {
    // Seed the random number generator
    rng_.seed(rd_());
}

void Food::generate(int map_width, int map_height) {
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Generate random coordinates within map bounds
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    position_.x = x_dist(rng_);
    position_.y = y_dist(rng_);
}

void Food::consume() {
    // In a real game, this might trigger regeneration or other behavior
    // For now, we just reset the position (this is a placeholder)
    // The actual generation should be handled by the game loop
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isAtPosition(const Position& pos) const {
    return position_ == pos;
}

void Food::setPosition(const Position& pos) {
    position_ = pos;
}