#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : y_position(250.0), velocity(0.0) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity = -8.0;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity += 0.5;
    
    // Update the bird's position based on velocity
    y_position += velocity;
}

// Get y position implementation
double Bird::get_y_position() const {
    return y_position;
}