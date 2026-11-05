#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0},
      available_(false) {}

void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Mark food as available
    available_ = true;
}

void Food::consume() {
    // Mark food as unavailable when consumed
    available_ = false;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isAvailable() const {
    return available_;
}

void Food::setPosition(const Position& pos) {
    position_ = pos;
    available_ = true;
}