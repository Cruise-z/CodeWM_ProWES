#include "Score.h"

// Update the score based on game events
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::getScore() const {
    return score_;
}