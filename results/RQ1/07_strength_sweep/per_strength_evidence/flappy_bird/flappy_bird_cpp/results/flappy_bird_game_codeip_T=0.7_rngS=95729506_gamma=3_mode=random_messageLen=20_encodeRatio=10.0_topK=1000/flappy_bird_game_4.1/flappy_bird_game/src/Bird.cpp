#include "Bird.h"

Bird::Bird()
    : position_(300.0),
      velocity_(0.0) {}

void Bird::flap() {
    velocity_ = kFlapForce_;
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