#include "Score.h"

// Constructor initializes the score to zero
Score::Score() : score_(0) {}

// Update the score by adding the specified points
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::get_score() const {
    return score_;
}