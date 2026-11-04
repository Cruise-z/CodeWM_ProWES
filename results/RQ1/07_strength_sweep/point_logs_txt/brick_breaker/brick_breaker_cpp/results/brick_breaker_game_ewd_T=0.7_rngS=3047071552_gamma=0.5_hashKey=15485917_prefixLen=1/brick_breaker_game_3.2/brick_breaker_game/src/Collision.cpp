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
 * Checks if the ball has collided with a brick by comparing their positions
 * and dimensions. A collision occurs when the ball intersects with the brick.
 * 
 * @param ball The ball object to check collision for
 * @param brick The brick object to check collision with
 * @return bool True if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // If brick is destroyed, no collision possible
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
    double closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    double closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    
    // Calculate distance squared (avoiding sqrt for performance)
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Collision occurs if distance squared is less than or equal to radius squared
    return distance_squared <= (ball_radius * ball_radius);
}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle. This typically happens
 * when the ball hits the paddle's surface and should bounce off.
 * 
 * @param ball The ball object to check collision for
 * @param paddle The paddle object to check collision with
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
    
    // Check if ball's center is within paddle's bounds
    bool horizontal_collision = (ball_x + ball_radius >= paddle_x) && 
                                (ball_x - ball_radius <= paddle_x + paddle_width);
    
    bool vertical_collision = (ball_y + ball_radius >= paddle_y) && 
                              (ball_y - ball_radius <= paddle_y + paddle_height);
    
    return horizontal_collision && vertical_collision;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the boundaries of the game area.
 * This typically results in the ball bouncing off the wall.
 * 
 * @param ball The ball object to check collision for
 * @param window_width Width of the game window
 * @param window_height Height of the game window
 * @return bool True if collision with wall occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, double window_width, double window_height) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Check for collision with left or right walls
    if ((ball_x - ball_radius <= 0) || (ball_x + ball_radius >= window_width)) {
        return true;
    }
    
    // Check for collision with top or bottom walls
    if ((ball_y - ball_radius <= 0) || (ball_y + ball_radius >= window_height)) {
        return true;
    }
    
    return false;
}