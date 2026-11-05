#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation - increments the score
void Score::update() {
    score_++;
}

// Get score getter
int Score::getScore() const {
    return score_;
}