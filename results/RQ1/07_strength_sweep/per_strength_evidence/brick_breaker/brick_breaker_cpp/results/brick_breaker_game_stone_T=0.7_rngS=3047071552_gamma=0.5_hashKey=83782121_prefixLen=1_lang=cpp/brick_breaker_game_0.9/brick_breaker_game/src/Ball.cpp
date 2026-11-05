/*
 * Implementation of the Ball class for the Pong game.
 * This file contains the implementation of all Ball member functions.
 */

#include "Ball.h"

/**
 * @brief Construct a new Ball object with default values
 */
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), radius_(10.0f) {}

/**
 * @brief Construct a new Ball object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param dx Initial X velocity
 * @param dy Initial Y velocity
 * @param radius Ball radius
 */
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float X position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float Y position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the X velocity of the ball
 * 
 * @return float X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the Y velocity of the ball
 * 
 * @return float Y velocity
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Get the radius of the ball
 * 
 * @return float Radius
 */
float Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the X position of the ball
 * 
 * @param x New X position
 */
void Ball::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the ball
 * 
 * @param y New Y position
 */
void Ball::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the X velocity of the ball
 * 
 * @param dx New X velocity
 */
void Ball::setDx(float dx) {
    dx_ = dx;
}

/**
 * @brief Set the Y velocity of the ball
 * 
 * @param dy New Y velocity
 */
void Ball::setDy(float dy) {
    dy_ = dy;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X position
 * @param y New Y position
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Reverse the X velocity of the ball
 * 
 * Used for bouncing off walls or paddles.
 */
void Ball::reverseDx() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the Y velocity of the ball
 * 
 * Used for bouncing off walls or bricks.
 */
void Ball::reverseDy() {
    dy_ = -dy_;
}