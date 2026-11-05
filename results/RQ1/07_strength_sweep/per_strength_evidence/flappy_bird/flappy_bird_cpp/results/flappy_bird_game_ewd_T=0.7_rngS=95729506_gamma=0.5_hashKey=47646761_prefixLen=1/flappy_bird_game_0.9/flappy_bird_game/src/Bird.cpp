#include "Bird.h"

// Constructor implementation
Bird::Bird() : position(0) {}

// Flap method implementation
void Bird::flap() {
    position++;
}

// Fall method implementation
void Bird::fall() {
    position--;
}

// Get position method implementation
int Bird::get_position() const {
    return position;
}