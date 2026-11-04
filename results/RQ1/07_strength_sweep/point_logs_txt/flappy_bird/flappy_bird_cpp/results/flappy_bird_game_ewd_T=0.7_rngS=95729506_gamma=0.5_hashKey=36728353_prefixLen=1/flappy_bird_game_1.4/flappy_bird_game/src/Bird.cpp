#include "Bird.h"

Bird::Bird() 
    : position_(0.0), 
      velocity_(0.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    velocity_ = kFlapStrength_;
}

void Bird::fall() {
    velocity_ += kGravity_;
    position_ += velocity_;
}

double Bird::getPosition() const {
    return position_;
}

double Bird::getVelocity() const {
    return velocity_;
}