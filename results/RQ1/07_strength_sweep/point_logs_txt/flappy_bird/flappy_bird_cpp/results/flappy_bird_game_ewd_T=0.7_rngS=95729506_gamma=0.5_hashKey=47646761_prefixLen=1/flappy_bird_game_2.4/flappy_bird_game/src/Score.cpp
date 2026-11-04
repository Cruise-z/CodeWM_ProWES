#include "Score.h"

// Constructor implementation
Score::Score() : value_(0) {}

// Update method implementation
void Score::update() {
    value_ += 1;  // Increment score by 1
}

// Get value method implementation
int Score::get_value() const {
    return value_;
}