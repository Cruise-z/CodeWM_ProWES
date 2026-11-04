#include "Bird.h"

Bird::Bird() : y_position(INITIAL_Y), velocity(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    velocity = FLAP_FORCE;
}

void Bird::fall() {
    velocity += GRAVITY;
    
    // Cap the maximum falling speed
    if (velocity > MAX_FALL_SPEED) {
        velocity = MAX_FALL_SPEED;
    }
    
    y_position += velocity;
}

float Bird::getY() const {
    return y_position;
}

float Bird::getVelocity() const {
    return velocity;
}