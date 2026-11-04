#include "Bird.h"

Bird::Bird() : position_(0) {}

Bird::~Bird() = default;

void Bird::flap() {
    position_ += kLift;
}

void Bird::fall() {
    position_ += kGravity;
}

int Bird::GetPosition() const {
    return position_;
}