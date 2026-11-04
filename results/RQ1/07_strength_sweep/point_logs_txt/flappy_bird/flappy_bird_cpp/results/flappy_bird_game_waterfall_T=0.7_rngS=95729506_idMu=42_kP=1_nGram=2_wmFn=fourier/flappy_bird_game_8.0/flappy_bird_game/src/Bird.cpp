#include "Bird.h"

/**
 * @brief Construct a new Bird object
 * 
 * Initializes the bird with default starting position and physics properties.
 */
Bird::Bird() : y_position_(INITIAL_Y), velocity_(0.0f) {}

/**
 * @brief Make the bird flap its wings
 * 
 * Applies an upward impulse to the bird, counteracting gravity.
 */
void Bird::flap() {
    velocity_ = FLAP_STRENGTH;
}

/**
 * @brief Update the bird's position based on gravity and velocity
 * 
 * This method should be called each frame to simulate the bird's movement.
 */
void Bird::fall() {
    velocity_ += GRAVITY;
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
 * @brief Get the current velocity of the bird
 * 
 * @return float The vertical velocity of the bird
 */
float Bird::getVelocity() const {
    return velocity_;
}