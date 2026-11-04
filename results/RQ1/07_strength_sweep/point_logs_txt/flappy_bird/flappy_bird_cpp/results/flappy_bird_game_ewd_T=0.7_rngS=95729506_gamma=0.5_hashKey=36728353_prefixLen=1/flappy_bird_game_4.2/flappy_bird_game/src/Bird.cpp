#include "Bird.h"

Bird::Bird() : y_(300.0f), velocity_(0.0f) {}

void Bird::flap() {
    velocity_ = FLAP_STRENGTH_;
}

void Bird::fall() {
    velocity_ += GRAVITY_;
    y_ += velocity_;
}

float Bird::getY() const {
    return y_;
}

float Bird::getVelocity() const {
    return velocity_;
}