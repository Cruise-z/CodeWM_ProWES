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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

class Ball {
 public:
  // Constructor initializes ball with default position and velocity
  Ball();

  // Move the ball according to its current velocity
  void move();

  // Get the current x position of the ball
  float getX() const;

  // Get the current y position of the ball
  float getY() const;

  // Set the position of the ball
  void setPosition(float x, float y);

  // Get the velocity in x direction
  float getVelocityX() const;

  // Get the velocity in y direction
  float getVelocityY() const;

  // Set the velocity of the ball
  void setVelocity(float vx, float vy);

 private:
  // Current position of the ball
  float x_;
  float y_;

  // Velocity of the ball in x and y directions
  float velocity_x_;
  float velocity_y_;
};

#endif  // INCLUDE_BALL_H_