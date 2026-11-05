#include "Bird.h"

Bird::Bird() : position_(0.0), velocity_(0.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -5.0;  // Adjust this value to control flap strength
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5;  // Adjust this value to control gravity strength
    
    // Update position based on velocity
    position_ += velocity_;
}