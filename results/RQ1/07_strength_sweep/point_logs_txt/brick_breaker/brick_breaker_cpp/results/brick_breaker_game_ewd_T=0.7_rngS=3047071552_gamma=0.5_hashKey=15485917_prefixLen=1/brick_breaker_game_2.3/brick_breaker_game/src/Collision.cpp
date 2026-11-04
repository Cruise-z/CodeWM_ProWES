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
#include "Ball.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 * 
 * Initializes the collision detector with default parameters.
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with the given brick based on their positions
 * and dimensions. A collision is detected when the ball's bounding box intersects
 * with the brick's bounding box.
 * 
 * @param ball The ball entity to check for collision
 * @param brick The brick entity to check for collision
 * @return true If collision is detected
 * @return false If no collision is detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    
    // Get brick position and dimensions
    int brick_x = brick.getX();
    int brick_y = brick.getY();
    
    // Define ball radius (assuming circular ball)
    static constexpr int kBallRadius = 10;
    
    // Define brick dimensions
    static constexpr int kBrickWidth = 50;
    static constexpr int kBrickHeight = 20;
    
    // Calculate the closest point on the brick to the ball
    int closest_x = std::max(brick_x, std::min(ball_x, brick_x + kBrickWidth));
    int closest_y = std::max(brick_y, std::min(ball_y, brick_y + kBrickHeight));
    
    // Calculate distance between ball center and closest point
    int dx = ball_x - closest_x;
    int dy = ball_y - closest_y;
    
    // Check if distance is less than or equal to ball radius
    return (dx * dx + dy * dy) <= (kBallRadius * kBallRadius);
}