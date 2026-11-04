#include "Score.h"

// Constructor implementation
Score::Score() : value(0) {}

// Update method implementation
void Score::update() {
    // Increment the score by 1
    value += 1;
}

// Get value method implementation
int Score::get_value() const {
    return value;
}