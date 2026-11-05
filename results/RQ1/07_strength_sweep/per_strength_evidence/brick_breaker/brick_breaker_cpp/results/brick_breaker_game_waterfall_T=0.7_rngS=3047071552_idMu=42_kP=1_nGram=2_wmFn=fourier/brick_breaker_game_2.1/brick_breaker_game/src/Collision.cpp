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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball coordinates
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    // Get paddle coordinates and dimensions
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= paddleX && 
            ballX <= paddleX + paddleWidth && 
            ballY >= paddleY && 
            ballY <= paddleY + paddleHeight);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball coordinates
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    // Get brick coordinates and dimensions
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= brickX && 
            ballX <= brickX + brickWidth && 
            ballY >= brickY && 
            ballY <= brickY + brickHeight);
}