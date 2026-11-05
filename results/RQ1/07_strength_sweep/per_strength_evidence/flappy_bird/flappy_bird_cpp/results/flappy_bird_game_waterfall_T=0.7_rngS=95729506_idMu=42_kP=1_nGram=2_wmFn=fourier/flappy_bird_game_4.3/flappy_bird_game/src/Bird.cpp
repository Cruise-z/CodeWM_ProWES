#include "Bird.h"

Bird::Bird() : x_(100.0f), y_(300.0f), velocity_(0.0f) {}

void Bird::flap() {
    velocity_ = -10.0f;
}

void Bird::fall() {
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