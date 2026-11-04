#include "Bird.h"

/**
 * @brief Construct a new Bird object with default position and velocity.
 */
Bird::Bird() : y_position_(300.0f), velocity_(0.0f) {}

/**
 * @brief Make the bird flap its wings.
 * 
 * This method applies an upward impulse to the bird's velocity,
 * simulating the flapping motion.
 */
void Bird::flap() {
    velocity_ = kFlapImpulse;
}

/**
 * @brief Apply gravity to make the bird fall.
 * 
 * This method updates the bird's position based on its current velocity
 * and the gravitational pull.
 */
void Bird::fall() {
    velocity_ += kGravity;
    y_position_ += velocity_;
}

/**
 * @brief Get the current Y position of the bird.
 * 
 * @return float The Y coordinate of the bird's position.
 */
float Bird::GetY() const {
    return y_position_;
}

/**
 * @brief Get the current Y velocity of the bird.
 * 
 * @return float The vertical velocity of the bird.
 */
float Bird::GetVelocity() const {
    return velocity_;
}