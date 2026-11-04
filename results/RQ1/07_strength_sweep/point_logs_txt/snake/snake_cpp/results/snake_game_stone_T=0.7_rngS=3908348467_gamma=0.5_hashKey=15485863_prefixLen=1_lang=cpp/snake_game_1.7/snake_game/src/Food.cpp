#include "Food.h"
#include <random>

Food::Food() : is_eaten_(true) {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 19); // Assuming map size is 20x20
    
    // Generate initial food position
    Generate();
}

void Food::Generate() {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 19); // Assuming map size is 20x20
    
    // Generate random position
    position_.x = dis(gen);
    position_.y = dis(gen);
    
    // Mark as not eaten
    is_eaten_ = false;
}

void Food::SetPosition(const Position& position) {
    position_ = position;
    is_eaten_ = false;
}

Position Food::GetPosition() const {
    return position_;
}

bool Food::IsEaten() const {
    return is_eaten_;
}