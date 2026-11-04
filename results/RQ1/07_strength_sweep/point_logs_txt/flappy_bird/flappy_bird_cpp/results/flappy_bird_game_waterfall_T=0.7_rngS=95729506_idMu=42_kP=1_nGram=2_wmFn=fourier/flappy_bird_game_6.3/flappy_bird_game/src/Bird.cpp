#include "Bird.h"

/**
 * @brief Construct a new Bird object
 * 
 * Initializes the bird with default starting position and physics properties.
 */
Bird::Bird() : y_position(INITIAL_Y), velocity(0.0f) {}

/**
 * @brief Make the bird flap its wings
 * 
 * Applies an upward impulse to the bird, counteracting gravity.
 */
void Bird::flap() {
    velocity = FLAP_FORCE;
}

/**
 * @brief Update the bird's position based on physics
 * 
 * Applies gravity to the bird's velocity and updates its position accordingly.
 */
void Bird::fall() {
    velocity += GRAVITY;
    
    // Apply terminal velocity
    if (velocity > TERMINAL_VELOCITY) {
        velocity = TERMINAL_VELOCITY;
    }
    
    y_position += velocity;
}

/**
 * @brief Get the current Y position of the bird
 * 
 * @return float The vertical position of the bird
 */
float Bird::getY() const {
    return y_position;
}

/**
 * @brief Get the current Y velocity of the bird
 * 
 * @return float The vertical velocity of the bird
 */
float Bird::getVelocity() const {
    return velocity;
}