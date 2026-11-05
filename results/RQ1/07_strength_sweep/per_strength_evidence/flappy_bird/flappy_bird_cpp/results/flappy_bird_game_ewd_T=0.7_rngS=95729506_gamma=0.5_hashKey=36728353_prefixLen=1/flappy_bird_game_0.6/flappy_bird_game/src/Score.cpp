#include "Score.h"

Score::Score() 
    : score_(0) {}     // Initialize score to 0

void Score::update() {
    // Increment score by 1
    score_++;
}

int Score::getScore() const {
    return score_;
}