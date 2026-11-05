#include "Bird.h"

/**
 * @brief Construct a new Bird object
 */
Bird::Bird()
    : y_position_(300.0f),  // Default y position in the middle of the screen
      velocity_(0.0f) {     // Default velocity is zero
}

/**
 * @brief Make the bird flap
 * 
 * This method simulates the bird flapping its wings,
 * causing it to move upward.
 */
void Bird::flap() {
    // Apply an upward force to the bird
    velocity_ = -8.0f;  // Adjust this value to change the flap strength
}

/**
 * @brief Make the bird fall due to gravity
 * 
 * This method updates the bird's position based on gravity.
 */
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;  // Adjust this value to change gravity strength
    
    // Update the bird's position based on its velocity
    y_position_ += velocity_;
}

/**
 * @brief Get the bird's current y position
 * 
 * @return float The bird's y coordinate
 */
float Bird::getYPosition() const {
    return y_position_;
}

/**
 * @brief Get the bird's current velocity
 * 
 * @return float The bird's vertical velocity
 */
float Bird::getVelocity() const {
    return velocity_;
}