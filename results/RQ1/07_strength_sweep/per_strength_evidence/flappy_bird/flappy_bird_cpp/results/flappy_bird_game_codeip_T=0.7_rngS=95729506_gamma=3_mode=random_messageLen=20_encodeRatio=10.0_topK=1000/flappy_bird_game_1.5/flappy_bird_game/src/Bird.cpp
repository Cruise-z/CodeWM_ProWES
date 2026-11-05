#include "Bird.h"

// Constructor implementation
Bird::Bird() : position(0.0f), velocity(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity = -5.0f;
}

// Fall method implementation
void Bird::fall() {
    // When bird falls, gravity pulls it down
    velocity += 0.5f;
    position += velocity;
}

// Get position method implementation
float Bird::get_position() const {
    return position;
}