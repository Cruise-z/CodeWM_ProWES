#include "Food.h"
#include <random>

Food::Food(const Position& position)
    : position_(position), active_(true) {}

void Food::generate(const Map& map) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create distribution for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position within map bounds
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Mark food as active (visible/available)
    active_ = true;
}

void Food::consume() {
    // Mark food as inactive (consumed)
    active_ = false;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isActive() const {
    return active_;
}