#include "Bird.h"

Bird::Bird() 
    : x_(0.0), 
      y_(0.0), 
      velocity_(0.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    velocity_ = FLAP_FORCE;
}

void Bird::fall() {
    velocity_ += GRAVITY;
    y_ += velocity_;
}

double Bird::getX() const {
    return x_;
}

double Bird::getY() const {
    return y_;
}

void Bird::setX(double x) {
    x_ = x;
}

void Bird::setY(double y) {
    y_ = y;
}

void Bird::reset() {
    x_ = 0.0;
    y_ = 0.0;
    velocity_ = 0.0;
}