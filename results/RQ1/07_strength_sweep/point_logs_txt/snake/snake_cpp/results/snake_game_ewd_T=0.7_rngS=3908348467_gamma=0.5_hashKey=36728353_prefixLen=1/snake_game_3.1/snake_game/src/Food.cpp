#include "Food.h"
#include "Map.h"
#include <random>

Food::Food(const Map& map) 
    : map_(map),
      type_(FoodType::NORMAL) {
    // Generate initial food position
    generate();
}

void Food::generate() {
    position_ = generateRandomPosition();
}

void Food::consume() {
    // Food is consumed by setting its position to an invalid location
    // or simply not drawing it. For simplicity, we'll just set it to
    // a position that's outside the valid map range
    position_ = {-1, -1};
}

bool Food::isAtPosition(const Position& pos) const {
    return position_ == pos;
}

Position Food::getPosition() const {
    return position_;
}

void Food::setPosition(const Position& pos) {
    if (!map_.isValidPosition(pos)) {
        throw std::invalid_argument("Position is outside map boundaries");
    }
    
    position_ = pos;
}

FoodType Food::getType() const {
    return type_;
}

Position Food::generateRandomPosition() const {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Generate random position within map boundaries
    std::uniform_int_distribution<> dis_x(0, static_cast<int>(map_.getWidth()) - 1);
    std::uniform_int_distribution<> dis_y(0, static_cast<int>(map_.getHeight()) - 1);
    
    Position random_pos;
    random_pos.x = dis_x(gen);
    random_pos.y = dis_y(gen);
    
    return random_pos;
}