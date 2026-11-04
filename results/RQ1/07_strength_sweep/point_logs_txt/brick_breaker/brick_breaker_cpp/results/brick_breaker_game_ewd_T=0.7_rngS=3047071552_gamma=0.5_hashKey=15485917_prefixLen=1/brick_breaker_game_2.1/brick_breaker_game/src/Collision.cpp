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
 * @brief Detects collision between ball and brick
 * 
 * Determines whether the ball has collided with the given brick based on
 * their positions and dimensions. A collision occurs when the ball's bounds
 * overlap with the brick's bounds.
 * 
 * @param ball The ball object to check for collision
 * @param brick The brick object to check for collision
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if the brick is active before checking collision
    if (!brick.isActive()) {
        return false;
    }
    
    // Get ball properties
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int ball_radius = 10; // Assuming ball radius is 10 pixels
    
    // Get brick properties
    int brick_x = brick.getX();
    int brick_y = brick.getY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    int closest_x = ball_x < brick_x ? brick_x : (ball_x > brick_x + brick_width ? brick_x + brick_width : ball_x);
    int closest_y = ball_y < brick_y ? brick_y : (ball_y > brick_y + brick_height ? brick_y + brick_height : ball_y);
    
    // Calculate distance between ball center and closest point
    int distance_x = ball_x - closest_x;
    int distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt operation
    int distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Collision occurs if squared distance is less than or equal to squared radius
    return distance_squared <= (ball_radius * ball_radius);
}