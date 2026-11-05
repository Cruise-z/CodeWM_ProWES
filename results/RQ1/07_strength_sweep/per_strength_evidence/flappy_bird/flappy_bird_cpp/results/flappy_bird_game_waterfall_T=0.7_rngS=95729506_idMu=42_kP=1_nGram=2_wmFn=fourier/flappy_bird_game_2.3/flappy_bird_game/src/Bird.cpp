#include "Bird.h"

Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it goes upward with a fixed velocity
    velocity_ = -8.0f;  // Upward velocity
    y_ += velocity_;    // Update position
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;  // Gravity acceleration
    y_ += velocity_;    // Update position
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