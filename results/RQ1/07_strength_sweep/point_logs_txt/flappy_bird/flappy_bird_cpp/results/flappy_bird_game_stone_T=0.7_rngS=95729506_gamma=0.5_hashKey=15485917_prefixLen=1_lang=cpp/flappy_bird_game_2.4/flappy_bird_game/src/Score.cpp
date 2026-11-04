#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Update method implementation
void Score::update() {
    score_ += 1;
}

// Get score getter
int Score::getScore() const {
    return score_;
}