#include "Ball.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Ball object with default parameters
 */
Ball::Ball() : x_(400.0f), y_(300.0f), dx_(2.0f), dy_(2.0f), speed_(2.0f) {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

/**
 * @brief Construct a new Ball object with specified initial position and speed
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param speed Initial speed of the ball
 */
Ball::Ball(float x, float y, float speed) 
    : x_(x), y_(y), dx_(speed), dy_(speed), speed_(speed) {}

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
 * @brief Get the current X velocity of the ball
 * 
 * @return float X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the current Y velocity of the ball
 * 
 * @return float Y velocity
 */
float Ball::getDy() const {
    return dy_;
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
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Reverse the X velocity of the ball
 * 
 * Used for bouncing off walls or paddles
 */
void Ball::reverseX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the Y velocity of the ball
 * 
 * Used for bouncing off walls or bricks
 */
void Ball::reverseY() {
    dy_ = -dy_;
}

/**
 * @brief Reset the ball to starting position
 * 
 * Resets the ball to center of the screen with random direction
 */
void Ball::reset() {
    x_ = 400.0f;
    y_ = 300.0f;
    
    // Randomize direction but keep consistent speed
    int direction_x = (std::rand() % 2 == 0) ? -1 : 1;
    int direction_y = (std::rand() % 2 == 0) ? -1 : 1;
    
    dx_ = direction_x * speed_;
    dy_ = direction_y * speed_;
}