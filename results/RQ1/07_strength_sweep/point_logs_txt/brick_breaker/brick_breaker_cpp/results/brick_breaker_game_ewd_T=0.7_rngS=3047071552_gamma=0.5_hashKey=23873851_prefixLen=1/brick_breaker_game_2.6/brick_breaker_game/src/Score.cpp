#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Updates the score by adding the specified points
void Score::update(int points) {
    score_ += points;
}

// Gets the current score
int Score::getScore() const {
    return score_;
}