#include "Bird.h"

/**
 * @brief Construct a new Bird object with default parameters
 */
Bird::Bird() : y_position_(kInitialY), velocity_(0.0f) {}

/**
 * @brief Perform a flap action, changing the bird's velocity
 * 
 * This method simulates the bird flapping its wings, which causes an upward
 * change in velocity.
 */
void Bird::flap() {
    velocity_ = kFlapStrength;
}

/**
 * @brief Apply gravity to the bird, making it fall
 * 
 * This method updates the bird's position based on its current velocity
 * and the gravitational pull.
 */
void Bird::fall() {
    velocity_ += kGravity;
    y_position_ += velocity_;
}

/**
 * @brief Get the current Y position of the bird
 * 
 * @return float The Y coordinate of the bird's position
 */
float Bird::getY() const {
    return y_position_;
}

/**
 * @brief Get the current velocity of the bird
 * 
 * @return float The vertical velocity of the bird
 */
float Bird::getVelocity() const {
    return velocity_;
}