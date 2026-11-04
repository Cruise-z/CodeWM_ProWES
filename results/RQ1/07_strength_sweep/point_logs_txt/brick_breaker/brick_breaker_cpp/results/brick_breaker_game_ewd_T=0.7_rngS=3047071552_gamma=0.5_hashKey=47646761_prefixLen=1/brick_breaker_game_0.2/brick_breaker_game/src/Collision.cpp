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
    // Check if ball's x position is within paddle's x bounds
    bool x_collision = (ball.getX() >= paddle.getX() && 
                        ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position is within paddle's y bounds
    bool y_collision = (ball.getY() >= paddle.getY() && 
                        ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision detection if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Check if ball's x position is within brick's x bounds
    bool x_collision = (ball.getX() >= brick.getX() && 
                        ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position is within brick's y bounds
    bool y_collision = (ball.getY() >= brick.getY() && 
                        ball.getY() <= brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

// Handle collision response for ball and paddle
void Collision::respondToPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse Y velocity to bounce the ball upwards
    ball.reverseDY();
    
    // Adjust X velocity based on where the ball hit the paddle
    // Calculate relative hit position (from -1.0 to 1.0)
    float relativeIntersectX = (paddle.getX() + paddle.getWidth()/2) - ball.getX();
    relativeIntersectX = -relativeIntersectX; // Invert for correct direction
    
    // Normalize the relative intersection to range [-1, 1]
    float normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth()/2);
    
    // Calculate new X velocity based on hit position
    // The further from center, the more extreme the angle
    float bounceAngle = normalizedRelativeIntersectionX * 0.8f; // Max angle deviation
    ball.setDX(bounceAngle * ball.getDX()); // Adjust existing X velocity
}

// Handle collision response for ball and brick
void Collision::respondToBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse Y velocity to bounce the ball upwards
    ball.reverseDY();
    
    // Mark brick as destroyed
    brick.destroy();
}