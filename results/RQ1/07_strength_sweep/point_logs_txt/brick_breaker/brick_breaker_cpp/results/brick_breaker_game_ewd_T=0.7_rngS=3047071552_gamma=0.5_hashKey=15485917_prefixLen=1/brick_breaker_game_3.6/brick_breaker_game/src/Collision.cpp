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
 * This method checks if the ball has collided with the brick by
 * comparing their positions and dimensions.
 * 
 * @param ball The ball object to check collision with
 * @param brick The brick object to check collision with
 * @return bool True if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // If brick is already destroyed, no collision possible
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get brick properties
    double brick_x = brick.getX();
    double brick_y = brick.getY();
    double brick_width = brick.getWidth();
    double brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    double closest_x = ball_x;
    double closest_y = ball_y;
    
    // Clamp the ball's center coordinates to the brick's boundaries
    if (ball_x < brick_x) {
        closest_x = brick_x;
    } else if (ball_x > brick_x + brick_width) {
        closest_x = brick_x + brick_width;
    }
    
    if (ball_y < brick_y) {
        closest_y = brick_y;
    } else if (ball_y > brick_y + brick_height) {
        closest_y = brick_y + brick_height;
    }
    
    // Calculate distance between ball's center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    double distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if distance is less than or equal to ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}