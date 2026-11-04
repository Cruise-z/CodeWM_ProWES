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

#include "Collision.h"

/**
 * @brief Constructs a new Collision object
 * 
 * Initializes the collision handler with default settings.
 */
Collision::Collision() {}

/**
 * @brief Detects collision between ball and brick
 * 
 * Determines whether the ball has collided with the given brick
 * based on their positions and dimensions.
 * 
 * @param ball The ball object to check collision with
 * @param brick The brick object to check collision with
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ball_pos = ball.getPosition();
    auto ball_vel = ball.getVelocity();
    auto brick_pos = brick.getPosition();
    auto brick_dim = brick.getDimensions();
    
    // Check if brick is already destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate ball bounds
    float ball_left = ball_pos.first;
    float ball_right = ball_pos.first + 10; // Assuming ball width is 10
    float ball_top = ball_pos.second;
    float ball_bottom = ball_pos.second + 10; // Assuming ball height is 10
    
    // Calculate brick bounds
    float brick_left = brick_pos.first;
    float brick_right = brick_pos.first + brick_dim.first;
    float brick_top = brick_pos.second;
    float brick_bottom = brick_pos.second + brick_dim.second;
    
    // Check for collision
    return ball_right > brick_left &&
           ball_left < brick_right &&
           ball_bottom > brick_top &&
           ball_top < brick_bottom;
}