#include "Score.h"

// Constructor implementation
Score::Score() : value_(0) {}

// Update method implementation
void Score::update() {
    // Increment the score value
    value_ += 1;
}

// Get value method implementation
int Score::get_value() const {
    return value_;
}