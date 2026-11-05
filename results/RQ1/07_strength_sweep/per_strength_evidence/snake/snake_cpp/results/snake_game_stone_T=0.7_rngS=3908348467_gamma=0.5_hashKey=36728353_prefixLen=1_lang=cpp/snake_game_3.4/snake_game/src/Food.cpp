#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0},
      active_(false) {
}

void Food::generate(const Map& map) {
    // Seed the random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Mark food as active
    active_ = true;
}

void Food::consume(const Map& map) {
    // When food is consumed, mark it as inactive
    active_ = false;
    
    // Generate new food at a different location
    generate(map);
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isActive() const {
    return active_;
}