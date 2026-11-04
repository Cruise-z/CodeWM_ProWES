#include "Food.h"
#include "Map.h"
#include <random>

Food::Food(const Map& map)
    : map_(map),
      type_(FoodType::NORMAL) {
    // Initialize with empty food
    position_ = {0, 0};
}

void Food::generate(const std::vector<Position>& exclude_positions) {
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, static_cast<int>(map_.getWidth()) - 1);
    std::uniform_int_distribution<> dis_y(0, static_cast<int>(map_.getHeight()) - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating until we find a valid position that isn't excluded
    while (!valid_position) {
        new_position = {dis_x(gen), dis_y(gen)};
        valid_position = map_.isValidPosition(new_position);
        
        // Check if position is excluded
        if (valid_position) {
            for (const auto& exclude_pos : exclude_positions) {
                if (new_position == exclude_pos) {
                    valid_position = false;
                    break;
                }
            }
        }
    }
    
    position_ = new_position;
    type_ = FoodType::NORMAL;
}

FoodType Food::consume() {
    FoodType consumed_type = type_;
    // Mark food as empty after consumption
    type_ = FoodType::NORMAL;
    return consumed_type;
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

bool Food::isEmpty() const {
    // Food is considered empty if it has no type or position
    // In our implementation, we just check if the type is NORMAL (default)
    // This could be expanded to track actual existence
    return type_ == FoodType::NORMAL && position_.x == 0 && position_.y == 0;
}

bool Food::isValidPosition(const Position& pos) const {
    return map_.isValidPosition(pos);
}