#include "Bird.h"

Bird::Bird() : position_(0) {}

Bird::~Bird() = default;

void Bird::flap() {
    position_ += kFlapStrength;
}

void Bird::fall() {
    position_ += kGravity;
}

int Bird::getPosition() const {
    return position_;
}