#include "Bird.h"

// Constructor implementation
Bird::Bird() : height(250.0), velocity(0.0) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity = -8.0;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity += 0.5;
    
    // Update height based on velocity
    height += velocity;
}

// Get height getter
double Bird::getHeight() const {
    return height;
}

// Get velocity getter
double Bird::getVelocity() const {
    return velocity;
}