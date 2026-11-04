#include "Food.h"
#include <random>

Food::Food() {
    // Initialize food at a default position
    position_ = Position(0, 0);
}

void Food::Generate() {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, Map::WIDTH - 1);
    static std::uniform_int_distribution<> dis_y(0, Map::HEIGHT - 1);
    
    // Generate random position within map bounds
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
}

Position Food::GetPosition() const {
    return position_;
}

void Food::SetPosition(const Position& pos) {
    position_ = pos;
}