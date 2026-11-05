#include "Score.h"

// Constructor implementation
Score::Score() : value(0) {}

// Update method implementation
void Score::update() {
    value++;
}

// Get value method implementation
int Score::get_value() const {
    return value;
}