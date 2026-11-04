#include "Food.h"
#include "Map.h"
#include <random>

Food::Food(const Map& map)
    : position_{0, 0},
      type_(FoodType::NORMAL),
      map_(map) {
    // Generate initial food position
    generate();
}

void Food::generate() {
    position_ = generateRandomPosition();
    type_ = FoodType::NORMAL;
}

void Food::consume() {
    // Food is consumed by setting its position to an invalid location
    // or by removing it from the game state
    position_ = {-1, -1};  // Mark as consumed with invalid position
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
    
    return {dis_x(gen), dis_y(gen)};
}