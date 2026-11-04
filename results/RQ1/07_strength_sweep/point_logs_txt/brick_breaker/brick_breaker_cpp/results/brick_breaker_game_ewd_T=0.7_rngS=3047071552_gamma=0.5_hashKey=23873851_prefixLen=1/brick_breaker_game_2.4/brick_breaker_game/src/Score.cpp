#include "Score.h"

// Constructor implementation
Score::Score(int initial_score)
    : score_(initial_score) {}

// Update the score
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::getScore() const {
    return score_;
}