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
#include <cmath>

/**
 * @brief Detects collision between ball and brick
 * 
 * Checks if the ball has collided with the brick based on their positions.
 * A collision is detected when the distance between the centers of the
 * ball and brick is less than or equal to the sum of their radii.
 * 
 * @param ball The ball object to check collision with
 * @param brick The brick object to check collision with
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Define ball and brick radii
    const int kBallRadius = 10;
    const int kBrickWidth = 50;
    const int kBrickHeight = 20;
    
    // Get ball center position
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    
    // Get brick center position
    int brick_x = brick.getX() + kBrickWidth / 2;
    int brick_y = brick.getY() + kBrickHeight / 2;
    
    // Calculate distance between centers
    int dx = ball_x - brick_x;
    int dy = ball_y - brick_y;
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Collision occurs if distance is less than or equal to sum of radii
    // We use ball radius + half brick size as an approximation for collision detection
    double collision_radius = kBallRadius + std::max(kBrickWidth, kBrickHeight) / 2.0;
    
    return distance <= collision_radius;
}