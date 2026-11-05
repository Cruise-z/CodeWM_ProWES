#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Implement update method to increase the score
void Score::update() {
    score_++;
}

// Get the current score
int Score::getScore() const {
    return score_;
}