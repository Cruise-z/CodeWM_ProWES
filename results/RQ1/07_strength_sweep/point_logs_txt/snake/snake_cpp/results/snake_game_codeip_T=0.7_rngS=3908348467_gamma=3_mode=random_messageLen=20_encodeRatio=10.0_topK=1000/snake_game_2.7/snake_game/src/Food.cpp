#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0},
      is_present_{false} {
}

Position Food::generate() {
    // Generate a random position within the game area
    // Note: In a real implementation, this would need access to map dimensions
    // For now, we'll use a fixed range for demonstration purposes
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
    is_present_ = true;
    
    return position_;
}

bool Food::consume() {
    if (is_present_) {
        is_present_ = false;
        return true;
    }
    return false;
}

Position Food::get_position() const {
    return position_;
}

bool Food::is_present() const {
    return is_present_;
}