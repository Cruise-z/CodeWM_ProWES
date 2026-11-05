/*
 * Implementation of the Paddle class for the Pong game.
 * This file contains the implementation of all Paddle member functions.
 */

#include "Paddle.h"
#include "Ball.h"  // Required for collidesWith method

/**
 * @brief Construct a new Paddle object with default values
 */
Paddle::Paddle() 
    : x_(350.0f), y_(550.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

/**
 * @brief Construct a new Paddle object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Paddle width
 * @param height Paddle height
 * @param speed Movement speed
 */
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float X position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float Y position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float Width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float Height
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the movement speed of the paddle
 * 
 * @return float Speed
 */
float Paddle::getSpeed() const {
    return speed_;
}

/**
 * @brief Set the X position of the paddle
 * 
 * @param x New X position
 */
void Paddle::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the paddle
 * 
 * @param y New Y position
 */
void Paddle::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New X position
 * @param y New Y position
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle up
 * 
 * Updates the paddle's Y position to move it upward.
 */
void Paddle::moveUp() {
    y_ -= speed_;
}

/**
 * @brief Move the paddle down
 * 
 * Updates the paddle's Y position to move it downward.
 */
void Paddle::moveDown() {
    y_ += speed_;
}

/**
 * @brief Check if the paddle collides with the given ball
 * 
 * @param ball The ball to check collision with
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Paddle::collidesWith(const Ball& ball) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Check if ball's center is within paddle boundaries
    bool horizontalCollision = (ballX + ballRadius >= x_) && 
                               (ballX - ballRadius <= x_ + width_);
    
    bool verticalCollision = (ballY + ballRadius >= y_) && 
                             (ballY - ballRadius <= y_ + height_);
    
    return horizontalCollision && verticalCollision;
}