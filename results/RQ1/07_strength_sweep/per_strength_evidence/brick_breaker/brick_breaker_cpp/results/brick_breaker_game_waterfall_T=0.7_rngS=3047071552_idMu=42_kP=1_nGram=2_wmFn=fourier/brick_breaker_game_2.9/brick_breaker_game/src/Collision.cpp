/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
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
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get paddle properties
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closestX = ballX;
    float closestY = ballY;
    
    // Clamp the ball's center to the paddle boundaries
    if (ballX < paddleX) {
        closestX = paddleX;
    } else if (ballX > paddleX + paddleWidth) {
        closestX = paddleX + paddleWidth;
    }
    
    if (ballY < paddleY) {
        closestY = paddleY;
    } else if (ballY > paddleY + paddleHeight) {
        closestY = paddleY + paddleHeight;
    }
    
    // Calculate distance between ball's center and the closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    
    // Calculate the squared distance
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if the distance is less than or equal to the ball's radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get brick properties
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Only check collision if brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closestX = ballX;
    float closestY = ballY;
    
    // Clamp the ball's center to the brick boundaries
    if (ballX < brickX) {
        closestX = brickX;
    } else if (ballX > brickX + brickWidth) {
        closestX = brickX + brickWidth;
    }
    
    if (ballY < brickY) {
        closestY = brickY;
    } else if (ballY > brickY + brickHeight) {
        closestY = brickY + brickHeight;
    }
    
    // Calculate distance between ball's center and the closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    
    // Calculate the squared distance
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if the distance is less than or equal to the ball's radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between two bricks
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Get brick1 properties
    float brick1X = brick1.getX();
    float brick1Y = brick1.getY();
    float brick1Width = brick1.getWidth();
    float brick1Height = brick1.getHeight();
    
    // Get brick2 properties
    float brick2X = brick2.getX();
    float brick2Y = brick2.getY();
    float brick2Width = brick2.getWidth();
    float brick2Height = brick2.getHeight();
    
    // Only check collision if both bricks are not destroyed
    if (brick1.isDestroyed() || brick2.isDestroyed()) {
        return false;
    }
    
    // Simple axis-aligned bounding box (AABB) collision detection
    return (brick1X < brick2X + brick2Width &&
            brick1X + brick1Width > brick2X &&
            brick1Y < brick2Y + brick2Height &&
            brick1Y + brick1Height > brick2Y);
}