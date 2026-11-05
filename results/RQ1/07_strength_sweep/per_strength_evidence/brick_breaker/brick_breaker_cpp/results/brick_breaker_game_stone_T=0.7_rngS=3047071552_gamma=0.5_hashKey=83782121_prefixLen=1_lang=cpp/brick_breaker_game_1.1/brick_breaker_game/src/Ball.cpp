#include "Ball.h"

Ball::Ball(float x, float y, float radius)
    : x_(x), y_(y), velocity_x_(0.0f), velocity_y_(0.0f), radius_(radius) {}

void Ball::move() {
    updatePosition();
}

void Ball::updatePosition() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getRadius() const {
    return radius_;
}

void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

void Ball::setRadius(float radius) {
    radius_ = radius;
}

bool Ball::collidesWith(const Ball& other) const {
    float dx = x_ - other.x_;
    float dy = y_ - other.y_;
    float distance = sqrt(dx * dx + dy * dy);
    return distance < (radius_ + other.radius_);
}

bool Ball::collidesWithPaddle(float paddle_x, float paddle_y, float paddle_width, float paddle_height) const {
    // Simple axis-aligned bounding box collision
    return (x_ + radius_ > paddle_x && 
            x_ - radius_ < paddle_x + paddle_width &&
            y_ + radius_ > paddle_y && 
            y_ - radius_ < paddle_y + paddle_height);
}

bool Ball::collidesWithBrick(float brick_x, float brick_y, float brick_width, float brick_height) const {
    // Simple axis-aligned bounding box collision
    return (x_ + radius_ > brick_x && 
            x_ - radius_ < brick_x + brick_width &&
            y_ + radius_ > brick_y && 
            y_ - radius_ < brick_y + brick_height);
}