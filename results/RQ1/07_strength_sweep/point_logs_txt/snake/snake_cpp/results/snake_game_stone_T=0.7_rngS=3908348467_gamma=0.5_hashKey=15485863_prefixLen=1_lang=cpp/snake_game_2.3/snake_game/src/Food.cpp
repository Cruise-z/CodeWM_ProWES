#include "Food.h"
#include <random>

Food::Food() : is_eaten_(true) {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, Map::kWidth - 1);
    static std::uniform_int_distribution<> dis_y(0, Map::kHeight - 1);
    
    // Generate initial food position
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
    is_eaten_ = false;
}

void Food::Generate() {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, Map::kWidth - 1);
    static std::uniform_int_distribution<> dis_y(0, Map::kHeight - 1);
    
    // Generate new random position
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
    is_eaten_ = false;
}

Position Food::GetPosition() const {
    return position_;
}

bool Food::IsEaten() const {
    return is_eaten_;
}