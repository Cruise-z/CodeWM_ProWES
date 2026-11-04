#include "Ball.h"
#include <cmath>

Ball::Ball(float x, float y, float vx, float vy, float r)
    : position(x, y), velocity(vx, vy), radius(r) {}

void Ball::move() {
    position.first += velocity.first;
    position.second += velocity.second;
}

void Ball::setPosition(float x, float y) {
    position.first = x;
    position.second = y;
}

void Ball::setVelocity(float vx, float vy) {
    velocity.first = vx;
    velocity.second = vy;
}

std::pair<float, float> Ball::getPosition() const {
    return position;
}

std::pair<float, float> Ball::getVelocity() const {
    return velocity;
}

float Ball::getRadius() const {
    return radius;
}