#include "Food.h"
#include <random>

Food::Food() : consumed_(true) {}

Position Food::Generate() {
    // If food is already consumed, generate a new position
    if (consumed_) {
        static std::random_device rd;
        static std::mt19937 gen(rd());
        static std::uniform_int_distribution<> dis_x(0, Map::kWidth - 1);
        static std::uniform_int_distribution<> dis_y(0, Map::kHeight - 1);
        
        position_.x = dis_x(gen);
        position_.y = dis_y(gen);
        consumed_ = false;
    }
    
    return position_;
}

bool Food::Consume(const Position& position) {
    if (!consumed_ && position.x == position_.x && position.y == position_.y) {
        consumed_ = true;
        return true;
    }
    return false;
}

Position Food::GetPosition() const {
    return position_;
}