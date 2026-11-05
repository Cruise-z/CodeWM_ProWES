#include "Bird.h"

Bird::Bird() 
    : position_(200.0f),  // Default starting position
      velocity_(0.0f) {     // Default velocity
}

Bird::~Bird() = default;

void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -8.0f;  // Positive velocity means going up
}

void Bird::fall() {
    // Apply gravity - increase velocity downward
    velocity_ += 0.5f;
    
    // Update position based on velocity
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}