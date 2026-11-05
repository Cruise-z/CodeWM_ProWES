#include "Score.h"

// Constructor initializes the score to zero
Score::Score() : score_(0) {}

// Updates the score by incrementing it by 1
void Score::update() {
    score_++;
}

// Returns the current score
int Score::getScore() const {
    return score_;
}