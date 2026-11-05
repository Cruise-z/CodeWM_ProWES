#include "Bird.h"

Bird::Bird() : height(300.0), velocity(0.0) {}

void Bird::flap() {
    // Apply upward velocity when flapping
    velocity = -8.0;
}

void Bird::fall() {
    // Apply gravity to the bird
    velocity += 0.5;
    height += velocity;
}

double Bird::getHeight() const {
    return height;
}

double Bird::getVelocity() const {
    return velocity;
}