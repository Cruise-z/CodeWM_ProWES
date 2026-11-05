#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update the score
void Score::update() {
    score_ += 1;
}

// Get the current score
int Score::getScore() const {
    return score_;
}