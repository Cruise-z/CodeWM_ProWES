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

  // Get the current X position of the ball
  int getPositionX() const;

  // Get the current Y position of the ball
  int getPositionY() const;

  // Set the position of the ball
  void setPosition(int x, int y);

  // Get the current X velocity of the ball
  int getVelocityX() const;

  // Get the current Y velocity of the ball
  int getVelocityY() const;

  // Set the velocity of the ball
  void setVelocity(int vx, int vy);

 private:
  // Ball position coordinates
  int x_;
  int y_;

  // Ball velocity components
  int vx_;
  int vy_;
};

#endif  // INCLUDE_BALL_H_