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
 * @brief Detect collision between ball and brick
 * 
 * Checks if the given ball and brick are colliding based on their positions
 * and sizes. This is a simple axis-aligned bounding box (AABB) collision
 * detection algorithm.
 * 
 * @param ball The ball entity to check collision with
 * @param brick The brick entity to check collision with
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple AABB collision detection
    // Assuming ball and brick have some width and height
    // For simplicity, we'll use a fixed size for both entities
    const float BALL_SIZE = 10.0f;
    const float BRICK_SIZE = 50.0f;
    
    // Get positions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    
    // Check if ball and brick overlap
    return (ball_x + BALL_SIZE > brick_x && 
            ball_x < brick_x + BRICK_SIZE &&
            ball_y + BALL_SIZE > brick_y && 
            ball_y < brick_y + BRICK_SIZE);
}