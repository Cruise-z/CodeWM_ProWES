#include "Score.h"

// Constructor implementation
Score::Score(int initial_score) 
    : score_(initial_score) {}

// Update method implementation
void Score::update() {
    // Increment score by 1
    score_++;
}

// Get score
int Score::getScore() const {
    return score_;
}