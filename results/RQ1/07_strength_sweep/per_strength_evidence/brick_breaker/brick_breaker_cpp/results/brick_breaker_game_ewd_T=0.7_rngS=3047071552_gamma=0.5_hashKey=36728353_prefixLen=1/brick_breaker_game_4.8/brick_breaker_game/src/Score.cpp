#include "Score.h"

// Constructor initializes score to zero
Score::Score()
    : score_(0) {}

// Update the score based on game events
void Score::update() {
    score_ += 10;  // Increase score by 10 points for each event
}

// Get the current score
int Score::getScore() const {
    return score_;
}