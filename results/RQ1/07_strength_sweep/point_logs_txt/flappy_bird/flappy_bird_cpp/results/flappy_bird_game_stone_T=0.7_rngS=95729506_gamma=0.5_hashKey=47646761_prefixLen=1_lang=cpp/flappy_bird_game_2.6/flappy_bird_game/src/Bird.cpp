#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0.0), velocity_(0.0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap action - applies upward force to the bird
void Bird::flap() {
    velocity_ = -5.0;  // Set upward velocity
}

// Fall action - applies gravity to the bird
void Bird::fall() {
    velocity_ += 0.5;  // Apply gravity
    position_ += velocity_;  // Update position based on velocity
}