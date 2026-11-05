#include "Bird.h"

Bird::Bird()
    : x_(100.0),
      y_(300.0),
      velocity_(0.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    velocity_ = FLAP_STRENGTH_;
}

void Bird::fall() {
    velocity_ += GRAVITY_;
    y_ += velocity_;
}

double Bird::getX() const {
    return x_;
}

double Bird::getY() const {
    return y_;
}

double Bird::getVelocity() const {
    return velocity_;
}