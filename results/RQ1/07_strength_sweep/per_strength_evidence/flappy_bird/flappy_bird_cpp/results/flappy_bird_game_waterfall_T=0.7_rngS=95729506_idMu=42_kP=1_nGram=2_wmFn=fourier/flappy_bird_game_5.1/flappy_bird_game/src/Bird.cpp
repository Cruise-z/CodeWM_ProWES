#include "Bird.h"

/**
 * @brief Construct a new Bird object
 * 
 * Initializes the bird with default starting position and physics properties
 */
Bird::Bird() : y_position_(kInitialY), velocity_(0.0f) {}

/**
 * @brief Make the bird flap upward
 * 
 * Applies an upward impulse to the bird's velocity, simulating a flap motion
 */
void Bird::flap() {
    velocity_ = kFlapImpulse;
}

/**
 * @brief Apply gravity to make the bird fall
 * 
 * Updates the bird's position based on gravity and current velocity
 */
void Bird::fall() {
    velocity_ += kGravity;
    y_position_ += velocity_;
}

/**
 * @brief Get the current Y position of the bird
 * 
 * @return float The vertical position of the bird
 */
float Bird::getY() const {
    return y_position_;
}

/**
 * @brief Get the current Y velocity of the bird
 * 
 * @return float The vertical velocity of the bird
 */
float Bird::getVelocity() const {
    return velocity_;
}