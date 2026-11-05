#include "Score.h"

// Constructor initializes score to zero
Score::Score(int initial_score) : score_(initial_score) {}

// Update the score when a tank is destroyed
void Score::update() {
    score_++;
}

// Get the current score
int Score::get_score() const {
    return score_;
}