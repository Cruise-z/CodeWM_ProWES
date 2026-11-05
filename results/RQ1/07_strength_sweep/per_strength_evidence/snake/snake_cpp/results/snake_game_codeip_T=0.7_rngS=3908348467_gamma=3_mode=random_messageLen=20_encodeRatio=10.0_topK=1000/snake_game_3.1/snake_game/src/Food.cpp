#include "Food.h"
#include <random>

Food::Food()
    : exists_(false) {
    // Initialize position to invalid values
    position_ = {-1, -1};
}

Food::~Food() = default;

Position Food::generate() {
    // Generate a random position between 0 and 9 for both x and y
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 9);
    
    position_ = {dis(gen), dis(gen)};
    exists_ = true;
    
    return position_;
}

bool Food::consume() {
    if (exists_) {
        exists_ = false;
        return true;
    }
    return false;
}

bool Food::exists() const {
    return exists_;
}

Position Food::get_position() const {
    return position_;
}