#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food()
    : position_(0, 0),
      positioned_(false),
      rng_(std::random_device{}()) {
}

void Food::generate(int map_width, int map_height) {
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Generate random position within map bounds
    std::uniform_int_distribution<int> x_dist(0, map_width - 1);
    std::uniform_int_distribution<int> y_dist(0, map_height - 1);
    
    position_.x = x_dist(rng_);
    position_.y = y_dist(rng_);
    
    positioned_ = true;
}

void Food::consume() {
    positioned_ = false;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isPositioned() const {
    return positioned_;
}

void Food::setPosition(const Position& position) {
    position_ = position;
    positioned_ = true;
}