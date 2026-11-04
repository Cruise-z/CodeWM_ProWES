#include "Score.h"

// Constructor implementation
Score::Score() : value_(0) {}

// Update the score by adding the given points
void Score::update(int points) {
    value_ += points;
}

// Get the current score value
int Score::getValue() const {
    return value_;
}