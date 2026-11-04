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
    // Get ball and paddle positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = ball_x < paddle_x ? paddle_x : 
                     (ball_x > paddle_x + paddle_width ? paddle_x + paddle_width : ball_x);
    float closest_y = ball_y < paddle_y ? paddle_y : 
                     (ball_y > paddle_y + paddle_height ? paddle_y + paddle_height : ball_y);
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= ball_radius * ball_radius;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closest_x = ball_x < brick_x ? brick_x : 
                     (ball_x > brick_x + brick_width ? brick_x + brick_width : ball_x);
    float closest_y = ball_y < brick_y ? brick_y : 
                     (ball_y > brick_y + brick_height ? brick_y + brick_height : ball_y);
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= ball_radius * ball_radius;
}