#include "Bird.h"

Bird::Bird(float x, float y) 
    : x_(x), y_(y), velocity_(0.0f) {}

void Bird::flap() {
    // Flap increases upward velocity
    velocity_ = -8.0f;
    y_ += velocity_;
}

void Bird::fall() {
    // Apply gravity to velocity
    velocity_ += 0.5f;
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