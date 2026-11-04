#include "Bird.h"

Bird::Bird() 
    : y_position_(300.0), 
      velocity_(0.0) {}

void Bird::flap() {
    velocity_ = FLAP_STRENGTH_;
}

void Bird::fall() {
    velocity_ += GRAVITY_;
    y_position_ += velocity_;
}

double Bird::get_y_position() const {
    return y_position_;
}

double Bird::get_velocity() const {
    return velocity_;
}