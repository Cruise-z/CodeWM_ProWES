#include "Bird.h"

Bird::Bird()
    : y_position_(300.0),
      velocity_(0.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    velocity_ = FLAP_STRENGTH_;
}

void Bird::fall() {
    velocity_ += GRAVITY_;
    y_position_ += velocity_;
}

double Bird::getYPosition() const {
    return y_position_;
}

double Bird::getVelocity() const {
    return velocity_;
}