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
 * @brief Construct a new Collision object
 * 
 * Initializes the collision detection system with default parameters.
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their
 * current positions and dimensions.
 * 
 * @param ball The ball object to check collision for
 * @param paddle The paddle object to check collision with
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball's x position is within paddle's x bounds
    bool x_collision = (ball_x + ball_radius >= paddle_x) && 
                       (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball's y position is within paddle's y bounds
    bool y_collision = (ball_y + ball_radius >= paddle_y) && 
                       (ball_y - ball_radius <= paddle_y + paddle_height);
    
    return x_collision && y_collision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their
 * current positions and dimensions.
 * 
 * @param ball The ball object to check collision for
 * @param brick The brick object to check collision with
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball's x position is within brick's x bounds
    bool x_collision = (ball_x + ball_radius >= brick_x) && 
                       (ball_x - ball_radius <= brick_x + brick_width);
    
    // Check if ball's y position is within brick's y bounds
    bool y_collision = (ball_y + ball_radius >= brick_y) && 
                       (ball_y - ball_radius <= brick_y + brick_height);
    
    return x_collision && y_collision;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries (walls).
 * 
 * @param ball The ball object to check collision for
 * @param window_width Width of the game window
 * @param window_height Height of the game window
 * @return bool True if collision with wall is detected, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Check for collision with left or right walls
    bool horizontal_collision = (ball_x - ball_radius <= 0.0f) || 
                                (ball_x + ball_radius >= window_width);
    
    // Check for collision with top or bottom walls
    bool vertical_collision = (ball_y - ball_radius <= 0.0f) || 
                              (ball_y + ball_radius >= window_height);
    
    return horizontal_collision || vertical_collision;
}