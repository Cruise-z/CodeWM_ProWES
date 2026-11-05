#include "Score.h"

// Constructor implementation - initializes score to zero
Score::Score() : score_(0) {}

// Update method implementation - adds points to the current score
void Score::update(int points) {
    score_ += points;
}

// Get score method implementation - returns the current score value
int Score::get_score() const {
    return score_;
}