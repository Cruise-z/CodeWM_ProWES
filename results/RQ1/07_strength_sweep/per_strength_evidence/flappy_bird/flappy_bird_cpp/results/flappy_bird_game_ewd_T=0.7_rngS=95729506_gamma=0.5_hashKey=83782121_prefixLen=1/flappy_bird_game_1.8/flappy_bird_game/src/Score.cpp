#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update method implementation - increments the score by 1
void Score::update() {
    score_++;
}

// Get score method implementation
int Score::getScore() const {
    return score_;
}