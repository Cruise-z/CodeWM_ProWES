#include "Bird.h"

Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    velocity_ = FLAP_STRENGTH_;
}

void Bird::fall() {
    velocity_ += GRAVITY_;
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}