#include "Ball.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Ball object with default settings
 * 
 * Initializes the ball at the center of the screen with
 * zero velocity and default speed.
 */
Ball::Ball() 
    : x_(400.0f),  // Center of 800px wide screen
      y_(300.0f),  // Center of 600px high screen
      dx_(0.0f),
      dy_(0.0f),
      speed_(2.0f) {
    // Seed random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Set initial random velocity
    setVelocity(
        (std::rand() % 2 == 0 ? 1.0f : -1.0f) * speed_,
        (std::rand() % 2 == 0 ? 1.0f : -1.0f) * speed_
    );
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float The X coordinate
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float The Y coordinate
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the X component of the ball's velocity
 * 
 * @return float The X velocity
 */
float Ball::getDX() const {
    return dx_;
}

/**
 * @brief Get the Y component of the ball's velocity
 * 
 * @return float The Y velocity
 */
float Ball::getDY() const {
    return dy_;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param dx New X velocity
 * @param dy New Y velocity
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Reverse the X velocity (bounce off vertical surfaces)
 * 
 * Changes the direction of the ball along the X axis.
 */
void Ball::bounceX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the Y velocity (bounce off horizontal surfaces)
 * 
 * Changes the direction of the ball along the Y axis.
 */
void Ball::bounceY() {
    dy_ = -dy_;
}

/**
 * @brief Reset the ball to its initial position and velocity
 * 
 * Sets the ball back to the center of the screen with
 * random initial velocity.
 */
void Ball::reset() {
    x_ = 400.0f;  // Center of 800px wide screen
    y_ = 300.0f;  // Center of 600px high screen
    
    // Set new random velocity
    setVelocity(
        (std::rand() % 2 == 0 ? 1.0f : -1.0f) * speed_,
        (std::rand() % 2 == 0 ? 1.0f : -1.0f) * speed_
    );
}