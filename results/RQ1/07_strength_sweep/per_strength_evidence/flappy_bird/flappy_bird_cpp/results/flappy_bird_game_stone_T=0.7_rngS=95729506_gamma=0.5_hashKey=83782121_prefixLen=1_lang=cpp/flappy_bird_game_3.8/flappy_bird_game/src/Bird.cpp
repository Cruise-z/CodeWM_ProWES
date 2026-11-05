#include "Bird.h"

// Constructor initializes bird at rest
Bird::Bird() : position_y(300.0), velocity(0.0) {}

// Make the bird flap upward
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity = -8.0;
}

// Apply gravity to make bird fall
void Bird::fall() {
    // Apply gravity to decrease position
    velocity += 0.5;
    position_y += velocity;
}

// Get current Y position of the bird
double Bird::getPosition() const {
    return position_y;
}

// Get current vertical velocity of the bird
double Bird::getVelocity() const {
    return velocity;
}