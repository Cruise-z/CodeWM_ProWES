#include "Bird.h"

/**
 * @brief Construct a new Bird object
 */
Bird::Bird()
    : y_position(300.0f),  // Start in the middle of the screen
      velocity(0.0f) {     // Initially stationary
}

/**
 * @brief Make the bird flap
 * 
 * This method simulates the bird flapping its wings,
 * which causes it to move upward.
 */
void Bird::flap() {
    velocity = FLAP_FORCE;
}

/**
 * @brief Let the bird fall due to gravity
 * 
 * This method updates the bird's position based on gravitational pull.
 */
void Bird::fall() {
    velocity += GRAVITY;
    y_position += velocity;
}

/**
 * @brief Get the bird's current y position
 * 
 * @return float The bird's y coordinate
 */
float Bird::getY() const {
    return y_position;
}

/**
 * @brief Get the bird's current velocity
 * 
 * @return float The bird's vertical velocity
 */
float Bird::getVelocity() const {
    return velocity;
}