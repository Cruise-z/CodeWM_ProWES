#include "Score.h"

// Constructor implementation
Score::Score()
    : score_(0) {}

// Update the score by adding the specified points
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::getScore() const {
    return score_;
}