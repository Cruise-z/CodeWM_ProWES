#include "Food.h"
#include <algorithm>
#include <random>

// Static member definition for random number generator
std::mt19937 Food::rng_;

Food::Food() : position_{0, 0}, is_available_(false) {
    // Initialize the random number generator with a seed
    rng_.seed(std::random_device{}());
}

void Food::generate(const Map& map) {
    if (map.getWidth() == 0 || map.getHeight() == 0) {
        throw std::invalid_argument("Map dimensions must be greater than zero");
    }
    
    // Generate random position within map boundaries
    std::uniform_int_distribution<uint16_t> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<uint16_t> y_dist(0, map.getHeight() - 1);
    
    position_.x = static_cast<int16_t>(x_dist(rng_));
    position_.y = static_cast<int16_t>(y_dist(rng_));
    
    is_available_ = true;
}

void Food::consume() {
    is_available_ = false;
}

Point Food::getPosition() const {
    return position_;
}

void Food::setPosition(const Point& position) {
    position_ = position;
    is_available_ = true;
}

bool Food::isAvailable() const {
    return is_available_;
}