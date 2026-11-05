#include "Food.h"
#include <random>

Food::Food() : is_eaten_(true) {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, Map::kWidth - 1);
    
    // Generate initial food position
    Generate();
}

void Food::Generate() {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> x_dis(0, Map::kWidth - 1);
    static std::uniform_int_distribution<> y_dis(0, Map::kHeight - 1);
    
    // Generate random position within map boundaries
    position_.x = x_dis(gen);
    position_.y = y_dis(gen);
    
    // Mark food as not eaten
    is_eaten_ = false;
}

Position Food::GetPosition() const {
    return position_;
}

bool Food::IsEaten() const {
    return is_eaten_;
}