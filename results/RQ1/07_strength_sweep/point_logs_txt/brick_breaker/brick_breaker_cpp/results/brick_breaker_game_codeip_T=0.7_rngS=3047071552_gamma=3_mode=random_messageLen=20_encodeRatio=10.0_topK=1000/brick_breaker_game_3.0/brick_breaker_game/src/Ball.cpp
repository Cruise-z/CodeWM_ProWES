#include "Ball.h"
#include <cmath>

// Default constructor initializes ball at center with zero velocity
Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f) {}

// Destructor
Ball::~Ball() = default;

// Move the ball based on its current velocity
std::string Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Ball moved successfully";
}

// Get the current x position of the ball
float Ball::get_x() const {
    return x_;
}

// Get the current y position of the ball
float Ball::get_y() const {
    return y_;
}

// Set the x position of the ball
void Ball::set_x(float x) {
    x_ = x;
}

// Set the y position of the ball
void Ball::set_y(float y) {
    y_ = y;
}

// Get the x velocity of the ball
float Ball::get_velocity_x() const {
    return velocity_x_;
}

// Get the y velocity of the ball
float Ball::get_velocity_y() const {
    return velocity_y_;
}

// Set the x velocity of the ball
void Ball::set_velocity_x(float vx) {
    velocity_x_ = vx;
}

// Set the y velocity of the ball
void Ball::set_velocity_y(float vy) {
    velocity_y_ = vy;
}