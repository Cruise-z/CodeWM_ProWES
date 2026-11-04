#include "Score.h"

// Constructor implementation with default value
Score::Score(int initial_score)
    : score_(initial_score) {}

// Get current score
int Score::getScore() const {
    return score_;
}

// Update score by adding points
void Score::update(int points) {
    score_ += points;
}