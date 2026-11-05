#include "Bird.h"

Bird::Bird() 
    : falling_(false), 
      position_(250.0f) {}

void Bird::flap() {
    falling_ = false;
    position_ = 250.0f;
}

void Bird::fall() {
    falling_ = true;
    position_ += 5.0f;
}

bool Bird::is_falling() const {
    return falling_;
}

float Bird::get_position() const {
    return position_;
}