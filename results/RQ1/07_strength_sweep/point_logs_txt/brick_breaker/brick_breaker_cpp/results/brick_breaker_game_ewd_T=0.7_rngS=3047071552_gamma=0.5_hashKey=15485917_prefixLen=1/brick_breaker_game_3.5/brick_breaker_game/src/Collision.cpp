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
 * Determines whether the given ball intersects with the given brick
 * based on their positions and dimensions.
 * 
 * @param ball The ball object to check for collision
 * @param brick The brick object to check for collision
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    auto ball_pos = ball.getPosition();
    auto ball_vel = ball.getVelocity();
    
    // Get brick properties
    auto brick_pos = brick.getPosition();
    auto brick_dims = brick.getDimensions();
    
    // Calculate ball bounding box
    float ball_left = ball_pos.first;
    float ball_right = ball_pos.first + 10;  // Assuming ball width is 10
    float ball_top = ball_pos.second;
    float ball_bottom = ball_pos.second + 10;  // Assuming ball height is 10
    
    // Calculate brick bounding box
    float brick_left = brick_pos.first;
    float brick_right = brick_pos.first + brick_dims.first;
    float brick_top = brick_pos.second;
    float brick_bottom = brick_pos.second + brick_dims.second;
    
    // Check for collision using axis-aligned bounding box (AABB) method
    return (ball_left < brick_right && 
            ball_right > brick_left && 
            ball_top < brick_bottom && 
            ball_bottom > brick_top);
}