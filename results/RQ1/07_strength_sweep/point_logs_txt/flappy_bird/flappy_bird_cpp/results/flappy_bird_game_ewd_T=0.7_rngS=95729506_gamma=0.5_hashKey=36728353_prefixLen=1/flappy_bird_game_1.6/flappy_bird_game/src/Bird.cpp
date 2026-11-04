#include "Bird.h"

// Default constructor implementation
Bird::Bird() 
    : x_(0.0), 
      y_(0.0), 
      velocity_(0.0) {}

// Flap method implementation
void Bird::flap() {
    velocity_ = FLAP_STRENGTH_;
}

// Fall method implementation
void Bird::fall() {
    velocity_ += GRAVITY_;
    y_ += velocity_;
}

// Getter implementations
double Bird::getX() const {
    return x_;
}

double Bird::getY() const {
    return y_;
}

double Bird::getVelocity() const {
    return velocity_;
}