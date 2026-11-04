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

bool Collision::detect(const Ball& ball, const Paddle& paddle) {
  // Calculate the closest point on the paddle to the ball
  float closestX = ball.getX() < paddle.getX() ? paddle.getX() : 
                   (ball.getX() > paddle.getX() + paddle.getWidth() ? 
                    paddle.getX() + paddle.getWidth() : ball.getX());
  float closestY = ball.getY() < paddle.getY() ? paddle.getY() : 
                   (ball.getY() > paddle.getY() + paddle.getHeight() ? 
                    paddle.getY() + paddle.getHeight() : ball.getY());

  // Calculate the distance between the ball's center and this closest point
  float distanceX = ball.getX() - closestX;
  float distanceY = ball.getY() - closestY;

  // If the distance is less than the ball's radius, there's a collision
  float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
  return distanceSquared < (ball.getRadius() * ball.getRadius());
}

bool Collision::detect(const Ball& ball, const Brick& brick) {
  // If the brick is destroyed, no collision is possible
  if (brick.isDestroyed()) {
    return false;
  }

  // Calculate the closest point on the brick to the ball
  float closestX = ball.getX() < brick.getX() ? brick.getX() : 
                   (ball.getX() > brick.getX() + brick.getWidth() ? 
                    brick.getX() + brick.getWidth() : ball.getX());
  float closestY = ball.getY() < brick.getY() ? brick.getY() : 
                   (ball.getY() > brick.getY() + brick.getHeight() ? 
                    brick.getY() + brick.getHeight() : ball.getY());

  // Calculate the distance between the ball's center and this closest point
  float distanceX = ball.getX() - closestX;
  float distanceY = ball.getY() - closestY;

  // If the distance is less than the ball's radius, there's a collision
  float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
  return distanceSquared < (ball.getRadius() * ball.getRadius());
}

bool Collision::detectWallCollision(const Ball& ball) {
  // Check if the ball hits any wall
  return (ball.getX() <= ball.getRadius() || 
          ball.getX() >= 640.0f - ball.getRadius() ||
          ball.getY() <= ball.getRadius() || 
          ball.getY() >= 480.0f - ball.getRadius());
}