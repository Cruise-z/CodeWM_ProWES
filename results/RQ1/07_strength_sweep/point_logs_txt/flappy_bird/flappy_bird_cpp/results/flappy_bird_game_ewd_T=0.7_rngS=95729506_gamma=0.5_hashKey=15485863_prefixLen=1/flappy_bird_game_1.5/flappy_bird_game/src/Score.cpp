#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update method implementation
void Score::update() {
    score_++;
}

// GetScore method implementation
int Score::GetScore() const {
    return score_;
}