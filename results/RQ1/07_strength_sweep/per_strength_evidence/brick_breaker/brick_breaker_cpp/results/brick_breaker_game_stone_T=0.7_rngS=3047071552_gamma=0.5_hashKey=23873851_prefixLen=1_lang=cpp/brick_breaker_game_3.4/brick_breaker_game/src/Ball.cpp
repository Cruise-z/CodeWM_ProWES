#include "Ball.h"

// Constructor implementation
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x(x), y(y), dx(dx), dy(dy), radius(radius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x += dx;
    y += dy;
}

// Set the position of the ball
void Ball::setPosition(float x, float y) {
    this->x = x;
    this->y = y;
}

// Set the velocity of the ball
void Ball::setVelocity(float dx, float dy) {
    this->dx = dx;
    this->dy = dy;
}

// Get the current x position of the ball
float Ball::getX() const {
    return x;
}

// Get the current y position of the ball
float Ball::getY() const {
    return y;
}

// Get the radius of the ball
float Ball::getRadius() const {
    return radius;
}

// Reverse the horizontal direction of the ball's velocity
void Ball::reverseXDirection() {
    dx = -dx;
}

// Reverse the vertical direction of the ball's velocity
void Ball::reverseYDirection() {
    dy = -dy;
}