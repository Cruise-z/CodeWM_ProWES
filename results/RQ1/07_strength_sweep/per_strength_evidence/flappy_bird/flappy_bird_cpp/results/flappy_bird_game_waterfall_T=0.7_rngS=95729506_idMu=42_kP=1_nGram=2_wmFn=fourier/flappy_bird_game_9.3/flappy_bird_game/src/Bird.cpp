#include "Bird.h"

/**
 * @brief Construct a new Bird object with default parameters
 */
Bird::Bird() : y_position(INITIAL_Y), velocity(0.0) {
    // Initialize bird with default starting position and zero velocity
}

/**
 * @brief Perform a flap action, changing the bird's velocity
 * 
 * This method simulates the bird flapping its wings, which increases
 * the bird's upward velocity.
 */
void Bird::flap() {
    velocity = FLAP_FORCE;
}

/**
 * @brief Update the bird's position based on physics
 * 
 * Applies gravity to the bird's velocity and updates its Y position
 * accordingly. This method should be called every frame.
 */
void Bird::fall() {
    velocity += GRAVITY;
    y_position += velocity;
}

/**
 * @brief Get the current Y position of the bird
 * 
 * @return double The bird's Y coordinate
 */
double Bird::GetY() const {
    return y_position;
}

/**
 * @brief Get the current velocity of the bird
 * 
 * @return double The bird's vertical velocity
 */
double Bird::GetVelocity() const {
    return velocity;
}