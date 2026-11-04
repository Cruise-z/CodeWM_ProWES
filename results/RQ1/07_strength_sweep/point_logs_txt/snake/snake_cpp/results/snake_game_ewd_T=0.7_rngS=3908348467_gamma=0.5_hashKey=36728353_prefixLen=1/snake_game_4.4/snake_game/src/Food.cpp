#include "Food.h"
#include <random>

Food::Food(const Map& map) 
    : map_(map),
      active_(false),
      type_(FoodType::NORMAL) {
    // Food starts inactive
}

void Food::generate() {
    // Generate a random position that is valid on the map
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, static_cast<int>(map_.getWidth() - 1));
    std::uniform_int_distribution<> y_dist(0, static_cast<int>(map_.getHeight() - 1));
    
    Position new_position;
    do {
        new_position = {x_dist(gen), y_dist(gen)};
    } while (!map_.isValidPosition(new_position));
    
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
    if (map_.isValidPosition(pos)) {
        position_ = pos;
        active_ = true;
    }
}

FoodType Food::getType() const {
    return type_;
}