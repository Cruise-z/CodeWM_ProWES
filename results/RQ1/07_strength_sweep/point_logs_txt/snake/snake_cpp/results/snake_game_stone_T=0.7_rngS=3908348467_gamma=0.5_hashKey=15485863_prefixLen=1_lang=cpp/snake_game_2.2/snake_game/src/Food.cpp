#include "Food.h"
#include <random>

Food::Food() : position_(0, 0), map_(nullptr) {
    // Initialize map pointer to nullptr
    // Food will be generated later when Generate() is called
}

void Food::Generate() {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Generate random position within map bounds
    // Note: In a real implementation, we would need access to the map
    // For now, we'll assume a standard 20x20 grid
    std::uniform_int_distribution<> dis_x(0, 19);
    std::uniform_int_distribution<> dis_y(0, 19);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
}

void Food::Consume() {
    // Reset food position when consumed
    // In a real implementation, this might trigger regeneration
    Generate();
}

Position Food::GetPosition() const {
    return position_;
}

void Food::SetPosition(const Position& pos) {
    position_ = pos;
}