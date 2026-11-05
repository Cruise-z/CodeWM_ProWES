#include "Bird.h"

Bird::Bird() : position(300.0), velocity(0.0) {}

void Bird::flap() {
    velocity = FLAP_STRENGTH;
}

void Bird::fall() {
    velocity += GRAVITY;
    position += velocity;
}

double Bird::getPosition() const {
    return position;
}

double Bird::getVelocity() const {
    return velocity;
}