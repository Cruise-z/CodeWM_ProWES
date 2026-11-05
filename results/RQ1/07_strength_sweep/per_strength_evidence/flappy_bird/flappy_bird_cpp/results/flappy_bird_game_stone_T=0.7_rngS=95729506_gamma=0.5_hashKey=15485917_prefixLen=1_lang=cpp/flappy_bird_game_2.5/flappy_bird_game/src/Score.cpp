#include "Score.h"

// Constructor implementation
Score::Score(int initial_score) 
    : score_(initial_score) {}

// Update method implementation - increases score by 1
void Score::update() {
    score_ += 1;
}

// Getter for score
int Score::getScore() const {
    return score_;
}