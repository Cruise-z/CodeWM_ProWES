#include "Score.h"

// Constructor initializes score to zero
Score::Score() : value(0) {}

// Increment the score by one
void Score::update() {
    value++;
}

// Get the current score value
int Score::getValue() const {
    return value;
}