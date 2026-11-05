#include "Score.h"

// Constructor initializes score to zero
Score::Score() : current_score(0) {}

// Update the score by adding points
void Score::update(int points) {
    current_score += points;
}

// Get the current score
int Score::get_score() const {
    return current_score;
}