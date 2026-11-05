#include "Food.h"
#include <random>

Food::Food() : active_(false) {
    // Initialize food as inactive
    position_ = Position(0, 0);
}

void Food::generate(int map_width, int map_height) {
    // Generate a random position within the map bounds
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
    
    // Activate the food
    active_ = true;
}

void Food::consume() {
    // Mark the food as consumed
    active_ = false;
}

Position Food::getPosition() const {
    // Return the current position of the food
    return position_;
}

void Food::setPosition(const Position& pos) {
    // Set the position of the food
    position_ = pos;
}

bool Food::isActive() const {
    // Return whether the food is currently active
    return active_;
}