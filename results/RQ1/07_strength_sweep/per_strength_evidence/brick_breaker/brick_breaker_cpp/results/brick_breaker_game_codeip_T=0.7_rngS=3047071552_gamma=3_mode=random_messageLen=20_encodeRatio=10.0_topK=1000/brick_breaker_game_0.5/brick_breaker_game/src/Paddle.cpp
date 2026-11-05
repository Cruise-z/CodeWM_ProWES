#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters
 */
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

/**
 * @brief Construct a new Paddle object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Paddle width
 * @param height Paddle height
 * @param speed Paddle movement speed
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
 * @return float Paddle width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float Paddle height
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the movement speed of the paddle
 * 
 * @return float Paddle speed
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
 * Updates the paddle's Y position upwards by its speed.
 */
void Paddle::moveUp() {
    y_ -= speed_;
}

/**
 * @brief Move the paddle down
 * 
 * Updates the paddle's Y position downwards by its speed.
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
    // Check if the ball's x-coordinate is within the paddle's x-range
    bool xCollision = (ball.getX() + ball.getRadius() >= x_) && 
                      (ball.getX() - ball.getRadius() <= x_ + width_);
    
    // Check if the ball's y-coordinate is within the paddle's y-range
    bool yCollision = (ball.getY() + ball.getRadius() >= y_) && 
                      (ball.getY() - ball.getRadius() <= y_ + height_);
    
    return xCollision && yCollision;
}