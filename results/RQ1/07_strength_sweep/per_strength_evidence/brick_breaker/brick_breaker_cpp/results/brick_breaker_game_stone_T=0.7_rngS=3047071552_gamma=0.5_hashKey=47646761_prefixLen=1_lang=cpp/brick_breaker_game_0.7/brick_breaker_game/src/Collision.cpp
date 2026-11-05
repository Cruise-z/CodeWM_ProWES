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

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    // Get paddle boundaries
    float paddleLeft = paddle.getLeft();
    float paddleRight = paddle.getRight();
    float paddleTop = paddle.getTop();
    float paddleBottom = paddle.getBottom();
    
    // Check if rectangles overlap
    return ballLeft < paddleRight &&
           ballRight > paddleLeft &&
           ballTop < paddleBottom &&
           ballBottom > paddleTop;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    // Get brick boundaries
    float brickLeft = brick.getLeft();
    float brickRight = brick.getRight();
    float brickTop = brick.getTop();
    float brickBottom = brick.getBottom();
    
    // Check if rectangles overlap
    return ballLeft < brickRight &&
           ballRight > brickLeft &&
           ballTop < brickBottom &&
           ballBottom > brickTop;
}

// Handle collision response for ball and paddle
void Collision::handlePaddleCollision(Ball& ball) const {
    // Reverse the Y velocity to bounce the ball upward
    ball.bounceY();
}

// Handle collision response for ball and brick
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse the Y velocity to bounce the ball upward
    ball.bounceY();
    
    // Mark the brick as destroyed
    brick.destroy();
}