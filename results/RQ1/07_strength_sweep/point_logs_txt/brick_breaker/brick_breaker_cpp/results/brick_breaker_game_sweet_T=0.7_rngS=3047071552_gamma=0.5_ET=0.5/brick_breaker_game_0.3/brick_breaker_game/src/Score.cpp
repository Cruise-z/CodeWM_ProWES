#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Get the current score value
int Score::getValue() const {
    return score_;
}

// Update the score
void Score::update(int points) {
    score_ += points;
}