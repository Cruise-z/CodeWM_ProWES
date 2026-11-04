#include "Food.h"
#include <random>
#include <ctime>

Food::Food()
    : position_{0, 0},
      active_(false) {
    // Seed the random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 100);
    
    // Initialize with a random position
    position_.x = dis(gen) % 10;
    position_.y = dis(gen) % 10;
    active_ = true;
}

Position Food::generate() {
    // Seed the random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 100);
    
    // Generate a new random position
    position_.x = dis(gen) % 10;
    position_.y = dis(gen) % 10;
    active_ = true;
    
    return position_;
}

bool Food::consume() {
    if (active_) {
        active_ = false;
        return true;
    }
    return false;
}

Position Food::get_position() const {
    return position_;
}

bool Food::is_active() const {
    return active_;
}