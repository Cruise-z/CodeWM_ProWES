#include "Ball.h"

// Constructor implementation
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(1.0f), dy_(1.0f) {}

// Destructor implementation
Ball::~Ball() = default;

// Get the current position of the ball
Ball::Position Ball::getPosition() const {
    return {x_, y_};
}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

// Set the velocity of the ball
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Get the current velocity of the ball
Ball::Velocity Ball::getVelocity() const {
    return {dx_, dy_};
}