#include "Food.h"
#include <random>

Food::Food() : current_position_{0, 0} {}

Position Food::Generate() {
    // Create random device and generator for position generation
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, Map::kWidth - 1);
    static std::uniform_int_distribution<> dis_y(0, Map::kHeight - 1);
    
    // Generate random position within map bounds
    current_position_.x = dis_x(gen);
    current_position_.y = dis_y(gen);
    
    return current_position_;
}

bool Food::Consume(const Position& position) {
    // Check if the given position matches current food position
    if (current_position_.x == position.x && current_position_.y == position.y) {
        // Food has been consumed, generate new food
        Generate();
        return true;
    }
    return false;
}