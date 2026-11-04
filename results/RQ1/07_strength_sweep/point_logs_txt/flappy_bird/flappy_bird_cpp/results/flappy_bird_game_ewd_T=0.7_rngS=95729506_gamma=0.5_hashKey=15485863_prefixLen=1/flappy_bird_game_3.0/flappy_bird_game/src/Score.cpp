#include "Score.h"

// Constructor implementation
Score::Score() : score_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update method implementation
void Score::update() {
    score_++;
}

// GetValue method implementation
int Score::GetValue() const {
    return score_;
}