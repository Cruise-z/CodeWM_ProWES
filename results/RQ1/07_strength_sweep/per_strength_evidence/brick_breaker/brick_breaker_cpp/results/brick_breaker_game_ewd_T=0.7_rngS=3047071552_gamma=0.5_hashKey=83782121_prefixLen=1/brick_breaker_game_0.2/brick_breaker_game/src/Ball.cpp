#include "Ball.h"

// Default constructor
Ball::Ball() 
    : x_(400.0f), 
      y_(300.0f), 
      velocity_x_(0.0f), 
      velocity_y_(0.0f), 
      radius_(10.0f) {}

// Constructor with custom properties
Ball::Ball(float x, float y, float velocity_x, float velocity_y, float radius)
    : x_(x), 
      y_(y), 
      velocity_x_(velocity_x), 
      velocity_y_(velocity_y), 
      radius_(radius) {}

// Move the ball according to its velocity
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

// Get the current X position of the ball
float Ball::getX() const {
    return x_;
}

// Get the current Y position of the ball
float Ball::getY() const {
    return y_;
}

// Get the ball's radius
float Ball::getRadius() const {
    return radius_;
}

// Set the ball's position
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the ball's velocity
void Ball::setVelocity(float velocity_x, float velocity_y) {
    velocity_x_ = velocity_x;
    velocity_y_ = velocity_y;
}

// Reverse the X velocity (bounce off walls or paddle)
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

// Reverse the Y velocity (bounce off ceiling or bricks)
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}