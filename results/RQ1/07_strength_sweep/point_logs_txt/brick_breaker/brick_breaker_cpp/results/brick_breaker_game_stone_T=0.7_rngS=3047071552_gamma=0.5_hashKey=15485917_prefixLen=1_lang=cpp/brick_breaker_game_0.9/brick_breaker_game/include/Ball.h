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
  // Default constructor
  Ball();

  // Move the ball according to its current velocity
  void move();

  // Get the current X position of the ball
  int getPositionX() const;

  // Get the current Y position of the ball
  int getPositionY() const;

  // Set the position of the ball
  void setPosition(int x, int y);

 private:
  // Ball's current X position
  int x_;

  // Ball's current Y position
  int y_;

  // Ball's velocity in X direction
  int velocity_x_;

  // Ball's velocity in Y direction
  int velocity_y_;
};

#endif  // INCLUDE_BALL_H_