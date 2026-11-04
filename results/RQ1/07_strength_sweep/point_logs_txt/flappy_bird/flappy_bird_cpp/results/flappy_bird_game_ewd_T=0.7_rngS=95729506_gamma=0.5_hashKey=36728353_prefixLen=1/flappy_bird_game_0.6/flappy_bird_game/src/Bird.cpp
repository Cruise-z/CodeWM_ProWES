#include "Bird.h"

Bird::Bird() 
    : position_y_(300.0f),  // Default starting position
      velocity_(0.0f) {}     // Default zero velocity

void Bird::flap() {
    // Flap increases upward velocity
    velocity_ = -8.0f;  // Positive velocity means moving up
}

void Bird::fall() {
    // Apply gravity - increase downward velocity
    velocity_ += 0.5f;
    
    // Update position based on velocity
    position_y_ += velocity_;
}

float Bird::getPosition() const {
    return position_y_;
}