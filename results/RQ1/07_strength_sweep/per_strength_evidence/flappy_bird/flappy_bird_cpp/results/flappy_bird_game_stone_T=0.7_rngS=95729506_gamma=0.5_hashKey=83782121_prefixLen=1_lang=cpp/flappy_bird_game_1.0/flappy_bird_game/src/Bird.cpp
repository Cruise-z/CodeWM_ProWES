#include "Bird.h"

// Constructor initializes bird properties
Bird::Bird() : position_y(250.0f), velocity(0.0f) {}

// Flap method increases the bird's upward velocity
void Bird::flap() {
    velocity = -8.0f;  // Positive velocity means going up
}

// Fall method applies gravity to the bird
void Bird::fall() {
    velocity += 0.5f;  // Gravity effect
    position_y += velocity;
}

// getPosition returns the current Y position of the bird
float Bird::getPosition() const {
    return position_y;
}