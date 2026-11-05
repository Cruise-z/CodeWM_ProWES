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
  float x_;      // X position of the ball
  float y_;      // Y position of the ball
  float dx_;     // X velocity of the ball
  float dy_;     // Y velocity of the ball
  float speed_;  // Speed of the ball

 public:
  // Constructor with default values
  explicit Ball(float x = 400.0f, float y = 300.0f, float dx = 2.0f, float dy = -2.0f, float speed = 5.0f);

  // Move the ball according to its velocity
  void move();

  // Getters for position
  float getPositionX() const;
  float getPositionY() const;

  // Setters for position
  void setPosition(float x, float y);

  // Getters for velocity
  float getVelocityX() const;
  float getVelocityY() const;

  // Setter for velocity
  void setVelocity(float dx, float dy);

  // Reset the ball to starting position and velocity
  void reset();
};

#endif  // INCLUDE_BALL_H_