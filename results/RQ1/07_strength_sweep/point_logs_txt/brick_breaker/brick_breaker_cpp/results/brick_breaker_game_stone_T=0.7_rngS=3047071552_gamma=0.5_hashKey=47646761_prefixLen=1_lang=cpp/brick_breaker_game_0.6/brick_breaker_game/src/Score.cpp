#include "Score.h"

// Default constructor
Score::Score() 
    : score_(0) {}

// Get the current score
int Score::getScore() const {
    return score_;
}

// Update the score by adding points
void Score::update(int points) {
    score_ += points;
}