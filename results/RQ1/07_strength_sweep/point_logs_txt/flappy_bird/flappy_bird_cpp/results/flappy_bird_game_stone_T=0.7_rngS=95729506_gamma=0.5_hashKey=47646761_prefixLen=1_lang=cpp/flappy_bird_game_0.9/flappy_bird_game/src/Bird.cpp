#include "Bird.h"

Bird::Bird() : position_(0) {}

void Bird::flap() {
    position_ += 1;
}

void Bird::fall() {
    position_ -= 1;
}

int Bird::get_position() const {
    return position_;
}