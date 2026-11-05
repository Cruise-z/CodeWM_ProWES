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
  float radius_; // Radius of the ball

 public:
  // Default constructor
  Ball();

  // Destructor
  ~Ball() = default;

  // Delete copy constructor and assignment operator to prevent copying
  Ball(const Ball&) = delete;
  Ball& operator=(const Ball&) = delete;

  // Getters
  float getX() const;
  float getY() const;
  float getRadius() const;

  // Setters
  void setPosition(float x, float y);
  void setVelocity(float dx, float dy);

  // Move the ball based on its current velocity
  void move();

  // Reverse the ball's vertical velocity (bounce off top/bottom walls)
  void bounceY();

  // Reverse the ball's horizontal velocity (bounce off sides)
  void bounceX();

  // Reset the ball to initial position and velocity
  void reset();
};

#endif  // INCLUDE_BALL_H_