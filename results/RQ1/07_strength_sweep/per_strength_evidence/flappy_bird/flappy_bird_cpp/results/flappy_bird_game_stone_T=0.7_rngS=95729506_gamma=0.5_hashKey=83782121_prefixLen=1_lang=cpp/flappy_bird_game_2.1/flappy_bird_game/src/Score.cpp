#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0) {
}

// Destructor implementation
Score::~Score() = default;

// Update method implementation - increases score by 1
void Score::update() {
    score_++;
}

// getScore method implementation - returns current score
int Score::getScore() const {
    return score_;
}