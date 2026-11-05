#include "Bird.h"

Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

void Bird::flap() {
    velocity_ = kFlapForce_;
}

void Bird::fall() {
    velocity_ += kGravity_;
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}

float Bird::getVelocity() const {
    return velocity_;
}