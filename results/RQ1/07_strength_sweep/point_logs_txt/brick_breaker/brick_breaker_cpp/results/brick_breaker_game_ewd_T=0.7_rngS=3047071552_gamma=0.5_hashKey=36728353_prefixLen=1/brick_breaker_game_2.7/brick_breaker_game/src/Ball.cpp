#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float velX, float velY)
    : position(x, y), velocity(velX, velY), radius(10.0f) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    position.first += velocity.first;
    position.second += velocity.second;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    position.first = x;
    position.second = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float vx, float vy) {
    velocity.first = vx;
    velocity.second = vy;
}

// Get the current position of the ball
std::pair<float, float> Ball::getPosition() const {
    return position;
}

// Get the current velocity of the ball
std::pair<float, float> Ball::getVelocity() const {
    return velocity;
}

// Get the radius of the ball
float Ball::getRadius() const {
    return radius;
}