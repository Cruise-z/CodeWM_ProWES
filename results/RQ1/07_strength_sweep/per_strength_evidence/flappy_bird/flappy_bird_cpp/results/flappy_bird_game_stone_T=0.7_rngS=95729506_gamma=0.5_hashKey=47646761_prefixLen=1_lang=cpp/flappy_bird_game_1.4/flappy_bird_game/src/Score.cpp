#include "Score.h"

// Constructor implementation
Score::Score() : value_(0) {}

// Update action increments score
void Score::update() {
    value_++;
}

// Get current score value
int Score::get_value() const {
    return value_;
}