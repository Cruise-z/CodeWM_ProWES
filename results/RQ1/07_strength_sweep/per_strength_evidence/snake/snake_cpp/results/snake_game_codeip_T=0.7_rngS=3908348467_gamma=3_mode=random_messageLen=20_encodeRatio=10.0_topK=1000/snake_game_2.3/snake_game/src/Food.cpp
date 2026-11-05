#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0},
      is_active_(false) {
    // Initialize food at a random position when created
    generate();
}

void Food::generate() {
    // Simple random generation for demonstration
    // In a real implementation, this might use a more sophisticated algorithm
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 9); // Assuming 10x10 grid for simplicity
    
    position_ = {dis(gen), dis(gen)};
    is_active_ = true;
}

void Food::consume() {
    is_active_ = false;
    // Food regeneration happens in the game loop after consumption
}

Position Food::get_position() const {
    return position_;
}

bool Food::is_active() const {
    return is_active_;
}