#include "Score.h"

// Constructor implementation
Score::Score() 
    : value_(0) {}     // Initialize score to zero

// Update method implementation
void Score::update() {
    // Increment score by 1
    value_++;
}

// Get value getter
int Score::getValue() const {
    return value_;
}