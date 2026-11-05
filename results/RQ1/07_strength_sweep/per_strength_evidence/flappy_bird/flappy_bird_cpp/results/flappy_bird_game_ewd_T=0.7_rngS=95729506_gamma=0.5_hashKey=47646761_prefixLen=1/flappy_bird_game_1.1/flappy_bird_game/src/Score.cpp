#include "Score.h"

// Constructor implementation
Score::Score() : value(0) {}

// Update score by incrementing it
void Score::update() {
    value++;
}

// Get current score value
int Score::get_value() const {
    return value;
}