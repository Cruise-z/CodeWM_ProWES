#include "Ball.h"

/**
 * @brief Construct a new Ball object with default parameters
 */
Ball::Ball()
    : x_(0.0),
      y_(0.0),
      dx_(0.0),
      dy_(0.0),
      radius_(10.0) {}

/**
 * @brief Get the current X position of the ball
 * @return double X coordinate
 */
double Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * @return double Y coordinate
 */
double Ball::getY() const {
    return y_;
}

/**
 * @brief Set the position of the ball
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the ball according to its velocity
 * @return std::string Status message
 */
std::string Ball::move() {
    x_ += dx_;
    y_ += dy_;
    return "Ball moved successfully";
}

/**
 * @brief Get the radius of the ball
 * @return double Radius
 */
double Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the radius of the ball
 * @param radius New radius value
 */
void Ball::setRadius(double radius) {
    radius_ = radius;
}

/**
 * @brief Get the X velocity of the ball
 * @return double X velocity
 */
double Ball::getDX() const {
    return dx_;
}

/**
 * @brief Get the Y velocity of the ball
 * @return double Y velocity
 */
double Ball::getDY() const {
    return dy_;
}

/**
 * @brief Set the velocity of the ball
 * @param dx New X velocity
 * @param dy New Y velocity
 */
void Ball::setVelocity(double dx, double dy) {
    dx_ = dx;
    dy_ = dy;
}