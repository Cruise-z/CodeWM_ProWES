/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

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
 * It affects the bird's vertical velocity to make it rise.
 */
void Bird::flap() {
    velocity = FLAP_STRENGTH;
}

/**
 * @brief Update the bird's position based on gravity and velocity.
 * 
 * This method should be called every frame to update the bird's physics.
 */
void Bird::fall() {
    velocity += GRAVITY;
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