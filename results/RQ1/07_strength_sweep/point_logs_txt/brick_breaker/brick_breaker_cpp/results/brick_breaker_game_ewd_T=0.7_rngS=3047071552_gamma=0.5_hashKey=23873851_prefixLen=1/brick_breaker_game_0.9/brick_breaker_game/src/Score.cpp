#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update the score
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::getScore() const {
    return score_;
}