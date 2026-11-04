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

  // Get the x-coordinate of the ball's position
  int getPositionX() const;

  // Get the y-coordinate of the ball's position
  int getPositionY() const;

  // Set the ball's position
  void setPosition(int x, int y);

 private:
  // Ball's x-coordinate position
  int x_;

  // Ball's y-coordinate position
  int y_;

  // Ball's horizontal velocity
  int dx_;

  // Ball's vertical velocity
  int dy_;
};

#endif  // INCLUDE_BALL_H_