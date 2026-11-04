#include "Score.h"

// Default constructor implementation
Score::Score() 
    : score_(0) {}

// Update method implementation
void Score::update() {
    score_++;
}

// Getter implementation
int Score::getValue() const {
    return score_;
}