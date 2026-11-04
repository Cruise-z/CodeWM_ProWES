#include "Ball.h"

// Constructor implementation
Ball::Ball(double startX, double startY, double startDx, double startDy, double ballRadius)
    : x(startX), y(startY), dx(startDx), dy(startDy), radius(ballRadius) {}

// Move the ball by updating its position based on velocity
void Ball::move() {
    x += dx;
    y += dy;
}

// Set the position of the ball
void Ball::setPosition(double newX, double newY) {
    x = newX;
    y = newY;
}

// Set the velocity of the ball
void Ball::setVelocity(double newDx, double newDy) {
    dx = newDx;
    dy = newDy;
}

// Get the current X position of the ball
double Ball::getX() const {
    return x;
}

// Get the current Y position of the ball
double Ball::getY() const {
    return y;
}

// Get the current X velocity of the ball
double Ball::getDX() const {
    return dx;
}

// Get the current Y velocity of the ball
double Ball::getDY() const {
    return dy;
}

// Get the radius of the ball
double Ball::getRadius() const {
    return radius;
}