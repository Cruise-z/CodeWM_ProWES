#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation - increases score by 1
void Score::update() {
    score_++;
}

// Getter for score
int Score::getScore() const {
    return score_;
}