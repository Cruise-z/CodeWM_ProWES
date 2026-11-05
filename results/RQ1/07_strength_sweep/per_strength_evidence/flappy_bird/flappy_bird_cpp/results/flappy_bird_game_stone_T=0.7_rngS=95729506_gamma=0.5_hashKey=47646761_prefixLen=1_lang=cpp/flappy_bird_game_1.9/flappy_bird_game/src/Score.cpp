#include "Score.h"

// Constructor implementation
Score::Score() : value_(0) {}

// Update method implementation
void Score::update() {
    // Increment the score by 1
    value_++;
}

// Get value method implementation
int Score::get_value() const {
    return value_;
}