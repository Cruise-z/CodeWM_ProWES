#include "Food.h"
#include <random>

Food::Food() : position_(0, 0), active_(false) {}

void Food::generate(int mapWidth, int mapHeight) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create distribution for random positions
    std::uniform_int_distribution<> xDist(0, mapWidth - 1);
    std::uniform_int_distribution<> yDist(0, mapHeight - 1);
    
    // Generate random position within map boundaries
    position_.x = xDist(gen);
    position_.y = yDist(gen);
    
    // Mark food as active
    active_ = true;
}

void Food::consume() {
    // Mark food as inactive when consumed
    active_ = false;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isActive() const {
    return active_;
}