#include "Food.h"
#include <random>

Food::Food(const Map& map) 
    : map_(map),
      active_(false),
      type_(FoodType::NORMAL) {
    // Food starts as inactive
    // The actual position will be set when generate() is called
}

void Food::generate() {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Generate random position within map boundaries
    std::uniform_int_distribution<> x_dist(0, static_cast<int>(map_.getWidth()) - 1);
    std::uniform_int_distribution<> y_dist(0, static_cast<int>(map_.getHeight()) - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating until we find a valid position (not occupied by snake)
    // For a simple implementation, we'll just generate a random position
    // In a full implementation, this would check against snake positions
    do {
        new_position.x = x_dist(gen);
        new_position.y = y_dist(gen);
        valid_position = map_.isValidPosition(new_position);
    } while (!valid_position);
    
    position_ = new_position;
    active_ = true;
    type_ = FoodType::NORMAL;
}

void Food::consume() {
    active_ = false;
}

bool Food::isActive() const {
    return active_;
}

Position Food::getPosition() const {
    return position_;
}

void Food::setPosition(const Position& pos) {
    if (!map_.isValidPosition(pos)) {
        throw std::invalid_argument("Position is outside map boundaries");
    }
    
    position_ = pos;
    active_ = true;
}

FoodType Food::getType() const {
    return type_;
}