#include "Score.h"

// Constructor initializes the score to zero
Score::Score() : score_(0) {}

// Destructor
Score::~Score() = default;

// Update method increments the score by 1
void Score::update() {
    score_++;
}

// getScore returns the current score
int Score::getScore() const {
    return score_;
}