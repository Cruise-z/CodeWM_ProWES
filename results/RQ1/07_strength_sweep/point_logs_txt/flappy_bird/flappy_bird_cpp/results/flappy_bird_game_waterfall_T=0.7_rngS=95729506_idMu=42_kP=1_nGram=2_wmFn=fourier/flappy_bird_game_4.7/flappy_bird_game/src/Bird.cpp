#include "Bird.h"

/**
 * @brief Construct a new Bird object with default parameters.
 */
Bird::Bird() : y_position(INITIAL_Y), velocity(0.0f) {}

/**
 * @brief Perform a flap action, changing the bird's velocity.
 * 
 * This method simulates the bird flapping its wings, which causes
 * an upward impulse to the bird's velocity.
 */
void Bird::flap() {
    velocity = FLAP_FORCE;
}

/**
 * @brief Update the bird's position based on gravity and velocity.
 * 
 * This method should be called each frame to update the bird's position
 * according to physics rules.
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
 * @brief Get the current Y position of the bird.
 * 
 * @return float The Y coordinate of the bird's position.
 */
float Bird::getY() const {
    return y_position;
}

/**
 * @brief Get the current velocity of the bird.
 * 
 * @return float The vertical velocity of the bird.
 */
float Bird::getVelocity() const {
    return velocity;
}