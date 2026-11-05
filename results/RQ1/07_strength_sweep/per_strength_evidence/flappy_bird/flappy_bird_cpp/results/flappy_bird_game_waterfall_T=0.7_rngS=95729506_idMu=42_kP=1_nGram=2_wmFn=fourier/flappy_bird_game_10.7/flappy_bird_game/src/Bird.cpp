#include "Bird.h"

/**
 * @brief Construct a new Bird object.
 * 
 * Initializes the bird with default starting position and physics properties.
 */
Bird::Bird() : y_position(INITIAL_Y), velocity(0.0f) {}

/**
 * @brief Destroy the Bird object.
 */
Bird::~Bird() = default;

/**
 * @brief Make the bird flap its wings.
 * 
 * This method applies an upward impulse to the bird, simulating a flap.
 * It increases the bird's vertical velocity to make it rise.
 */
void Bird::flap() {
    velocity = FLAP_FORCE;
}

/**
 * @brief Update the bird's position based on gravity and velocity.
 * 
 * This method should be called every frame to update the bird's physics.
 */
void Bird::fall() {
    velocity += GRAVITY;
    
    // Cap the maximum falling speed
    if (velocity > MAX_FALL_SPEED) {
        velocity = MAX_FALL_SPEED;
    }
    
    y_position += velocity;
}

/**
 * @brief Get the current Y position of the bird.
 * 
 * @return float The bird's current vertical position.
 */
float Bird::getY() const {
    return y_position;
}

/**
 * @brief Get the current vertical velocity of the bird.
 * 
 * @return float The bird's current vertical velocity.
 */
float Bird::getVelocity() const {
    return velocity;
}