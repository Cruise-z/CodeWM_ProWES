#include "Score.h"

// Constructor initializes score to zero
Score::Score() 
    : score_(0) {
}

// Update method increments the score by 1
void Score::update() {
    score_++;
}

// Get the current score
int Score::getScore() const {
    return score_;
}