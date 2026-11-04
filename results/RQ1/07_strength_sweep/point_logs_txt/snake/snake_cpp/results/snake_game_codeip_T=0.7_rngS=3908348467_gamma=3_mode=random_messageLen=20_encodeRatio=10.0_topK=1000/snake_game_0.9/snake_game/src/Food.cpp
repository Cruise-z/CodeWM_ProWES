#include "Food.h"
#include <random>

Food::Food()
    : position_{0, 0} {
    // Initialize with a default position
    generate();
}

void Food::generate() {
    // Generate food at a random position
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
}

void Food::generate(const Position& position) {
    // Generate food at specific position
    position_ = position;
}

void Food::consume() {
    // Reset food position when consumed
    // In a real implementation, this might be handled differently
    // For now, we'll just generate a new position
    generate();
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isAtPosition(const Position& position) const {
    return position_ == position;
}