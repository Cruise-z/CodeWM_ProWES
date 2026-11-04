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
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * This function determines whether the ball has collided with the paddle
 * based on their positions and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    int ballLeft = ball.getX();
    int ballRight = ball.getX() + 1;  // Assuming ball size is 1x1 for simplicity
    int ballTop = ball.getY();
    int ballBottom = ball.getY() + 1;
    
    int paddleLeft = paddle.getX();
    int paddleRight = paddle.getX() + 60;  // Paddle width is 60
    int paddleTop = paddle.getY();
    int paddleBottom = paddle.getY() + 10;  // Paddle height is 10
    
    // Check if rectangles overlap
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * This function determines whether the ball has collided with a brick
 * based on their positions and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    int ballLeft = ball.getX();
    int ballRight = ball.getX() + 1;  // Assuming ball size is 1x1 for simplicity
    int ballTop = ball.getY();
    int ballBottom = ball.getY() + 1;
    
    int brickLeft = brick.getX();
    int brickRight = brick.getX() + 10;  // Assuming brick width is 10
    int brickTop = brick.getY();
    int brickBottom = brick.getY() + 10;  // Assuming brick height is 10
    
    // Check if rectangles overlap
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
}