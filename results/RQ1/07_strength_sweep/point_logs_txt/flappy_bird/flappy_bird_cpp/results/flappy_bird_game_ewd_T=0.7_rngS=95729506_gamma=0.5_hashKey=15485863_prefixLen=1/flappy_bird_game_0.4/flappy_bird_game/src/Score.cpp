#include "Score.h"

// Constructor initializes score to zero
Score::Score() 
    : score_(0) {}

// Increment the score by one
void Score::update() {
    score_++;
}

// Get current score
int Score::getScore() const {
    return score_;
}