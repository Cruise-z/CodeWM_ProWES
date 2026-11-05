#include "Bird.h"

// Constructor implementation
Bird::Bird() : position(0) {}

// Flap action increases bird's position
void Bird::flap() {
    position++;
}

// Fall action decreases bird's position
void Bird::fall() {
    position--;
}

// Get current bird position
int Bird::get_position() const {
    return position;
}