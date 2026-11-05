#include "Bird.h"

Bird::Bird() 
    : flying_(false), 
      position_(300.0) {}

void Bird::flap() {
    flying_ = true;
    position_ += 50.0;  // Move bird up when flapping
}

void Bird::fall() {
    flying_ = false;
    position_ -= 5.0;   // Move bird down when not flapping
}

bool Bird::isFlying() const {
    return flying_;
}

double Bird::getPosition() const {
    return position_;
}