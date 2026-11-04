#include "Score.h"

// Constructor implementation with default value
Score::Score(int initial_score)
    : score_(initial_score) {}

// Get current score implementation
int Score::getScore() const {
    return score_;
}

// Update score implementation
void Score::update(int points) {
    score_ += points;
}