#include "Score.h"

// Construct a new Score instance with an initial score of zero
Score::Score() : score_(0) {}

// Update the score by adding the specified points
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::get_score() const {
    return score_;
}