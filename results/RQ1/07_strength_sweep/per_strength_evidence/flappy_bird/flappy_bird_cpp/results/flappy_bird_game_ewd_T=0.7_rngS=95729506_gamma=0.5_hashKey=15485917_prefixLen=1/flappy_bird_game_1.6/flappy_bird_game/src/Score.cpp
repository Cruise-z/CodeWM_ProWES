#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation - increases the score by 1
void Score::update() {
    score_++;
}

// Get the current score
int Score::getScore() const {
    return score_;
}