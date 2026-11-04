#include "Bird.h"

Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

void Bird::flap() {
    // Flap imparts an upward velocity
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;
    
    // Update the bird's Y position based on velocity
    y_ += velocity_;
}

float Bird::getX() const {
    return x_;
}

float Bird::getY() const {
    return y_;
}

float Bird::getVelocity() const {
    return velocity_;
}