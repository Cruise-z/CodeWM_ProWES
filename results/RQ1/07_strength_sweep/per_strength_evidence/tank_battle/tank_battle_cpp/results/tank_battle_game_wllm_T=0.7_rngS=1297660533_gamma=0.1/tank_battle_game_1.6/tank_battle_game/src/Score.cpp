#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update the score by adding points
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::get_score() const {
    return score_;
}