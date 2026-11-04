#include "Score.h"

// Constructor implementation
Score::Score() : value_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update method implementation
void Score::update() {
    value_++;
}

// Get value method implementation
int Score::getValue() const {
    return value_;
}