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
 private:
  float x_;     // X coordinate of the ball's position
  float y_;     // Y coordinate of the ball's position
  float dx_;    // X velocity of the ball
  float dy_;    // Y velocity of the ball

 public:
  // Constructor initializes the ball at the center with zero velocity
  Ball();

  // Move the ball according to its current velocity
  void move();

  // Get the current X position of the ball
  float getPositionX() const;

  // Get the current Y position of the ball
  float getPositionY() const;

  // Set the position of the ball
  void setPosition(float x, float y);

  // Get the X velocity of the ball
  float getVelocityX() const;

  // Get the Y velocity of the ball
  float getVelocityY() const;

  // Set the velocity of the ball
  void setVelocity(float dx, float dy);
};

#endif  // INCLUDE_BALL_H_