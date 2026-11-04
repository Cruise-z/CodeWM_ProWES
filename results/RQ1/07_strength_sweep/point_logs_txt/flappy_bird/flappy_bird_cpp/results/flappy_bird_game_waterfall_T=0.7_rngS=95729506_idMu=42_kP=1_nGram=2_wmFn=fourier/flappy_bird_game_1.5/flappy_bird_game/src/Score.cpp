#include "Score.h"

// Constructor implementation
Score::Score(int initial_score) 
    : score_(initial_score) {}

// Update method implementation
void Score::update() {
    // Increment the score by 1
    score_++;
}

// Get current score
int Score::getScore() const {
    return score_;
}