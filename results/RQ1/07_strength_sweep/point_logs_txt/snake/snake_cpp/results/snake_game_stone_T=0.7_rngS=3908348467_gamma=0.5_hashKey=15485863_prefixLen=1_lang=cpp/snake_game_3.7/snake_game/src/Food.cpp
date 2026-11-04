#include "Food.h"
#include <random>

Food::Food()
    : position_{-1, -1},
      active_(false) {
}

void Food::generate(std::int32_t map_width, std::int32_t map_height) {
    // Ensure valid map dimensions
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    // Generate random position within map bounds
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Activate the food
    active_ = true;
}

void Food::consume() {
    // Deactivate the food when consumed
    active_ = false;
}

const Position& Food::getPosition() const {
    return position_;
}

bool Food::isActive() const {
    return active_;
}

void Food::reset() {
    // Reset to inactive state at invalid position
    position_.x = -1;
    position_.y = -1;
    active_ = false;
}