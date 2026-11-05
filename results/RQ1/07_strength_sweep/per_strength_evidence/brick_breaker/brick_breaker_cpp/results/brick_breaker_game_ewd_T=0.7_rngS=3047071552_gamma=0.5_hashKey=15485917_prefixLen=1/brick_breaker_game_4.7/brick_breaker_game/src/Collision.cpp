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
 * @brief Detect collision between ball and brick
 * 
 * Determines whether the ball has collided with the given brick
 * using axis-aligned bounding box (AABB) collision detection.
 * 
 * @param ball The ball object to check collision for
 * @param brick The brick object to check collision against
 * @return bool True if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get brick properties
    double brick_x = brick.getX();
    double brick_y = brick.getY();
    double brick_width = brick.getWidth();
    double brick_height = brick.getHeight();
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    double closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    double closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    
    // Calculate distance squared
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Determines whether the ball has collided with the given paddle
 * using axis-aligned bounding box (AABB) collision detection.
 * 
 * @param ball The ball object to check collision for
 * @param paddle The paddle object to check collision against
 * @return bool True if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get paddle properties
    double paddle_x = paddle.getX();
    double paddle_y = paddle.getY();
    double paddle_width = paddle.getWidth();
    double paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    double closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    double closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    
    // Calculate distance squared
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Determines whether the ball has collided with the game boundaries
 * (left, right, top walls). Bottom wall collision is typically handled
 * by game logic rather than collision detection.
 * 
 * @param ball The ball object to check collision for
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with wall occurred, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, double screenWidth, double screenHeight) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Check collision with left wall
    if (ball_x - ball_radius <= 0) {
        return true;
    }
    
    // Check collision with right wall
    if (ball_x + ball_radius >= screenWidth) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // No collision with walls
    return false;
}