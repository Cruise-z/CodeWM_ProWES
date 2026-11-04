#include "Score.h"

// Constructor implementation
Score::Score(int initial_score)
    : score_(initial_score) {}

// Get current score
int Score::getScore() const {
    return score_;
}

// Update score
void Score::update(int points) {
    score_ += points;
}