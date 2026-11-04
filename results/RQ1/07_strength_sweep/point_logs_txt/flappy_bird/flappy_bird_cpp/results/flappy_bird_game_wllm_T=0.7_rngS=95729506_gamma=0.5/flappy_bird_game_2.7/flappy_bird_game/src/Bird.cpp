#include "Bird.h"

/**
 * @brief Construct a new Bird object
 */
Bird::Bird() : y_position_(300.0f), velocity_(0.0f) {}

/**
 * @brief Destroy the Bird object
 */
Bird::~Bird() = default;

/**
 * @brief Make the bird flap its wings
 * 
 * This method simulates the bird flapping its wings,
 * which causes it to move upward.
 */
void Bird::flap() {
    velocity_ = kFlapForce_;
}

/**
 * @brief Let the bird fall due to gravity
 * 
 * This method updates the bird's position based on gravity.
 */
void Bird::fall() {
    velocity_ += kGravity_;
    y_position_ += velocity_;
}