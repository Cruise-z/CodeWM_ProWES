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
#include <algorithm>

/**
 * @brief Detects collision between ball and brick
 * 
 * This method checks if the ball has collided with the brick by
 * comparing their positions and dimensions.
 * 
 * @param ball The ball entity to check collision for
 * @param brick The brick entity to check collision with
 * @return bool True if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming a fixed radius for the ball
    
    // Get brick properties
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball is within brick boundaries
    bool horizontal_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    bool vertical_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    // If both horizontal and vertical collisions occur, then there's a collision
    return horizontal_collision && vertical_collision;
}