#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0},
      is_active_(false) {
}

Position Food::generate() {
    // Simple random generation for demonstration
    // In a real implementation, this might use a more sophisticated algorithm
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 9);  // Assuming max 10x10 map
    static std::uniform_int_distribution<> dis_y(0, 9);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
    is_active_ = true;
    
    return position_;
}

bool Food::consume() {
    if (is_active_) {
        is_active_ = false;
        return true;
    }
    return false;
}

Position Food::get_position() const {
    return position_;
}

void Food::set_position(const Position& pos) {
    position_ = pos;
    is_active_ = true;
}