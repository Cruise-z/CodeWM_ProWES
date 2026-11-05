#include "Food.h"
#include <random>

Food::Food(const Map& map)
    : map_(map),
      active_(false),
      type_(FoodType::NORMAL) {
}

void Food::generate() {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, static_cast<int>(map_.getWidth() - 1));
    static std::uniform_int_distribution<> dis_y(0, static_cast<int>(map_.getHeight() - 1));
    
    // Generate random position
    Position new_position;
    do {
        new_position.x = dis_x(gen);
        new_position.y = dis_y(gen);
    } while (!map_.isValidPosition(new_position));  // Ensure position is valid
    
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