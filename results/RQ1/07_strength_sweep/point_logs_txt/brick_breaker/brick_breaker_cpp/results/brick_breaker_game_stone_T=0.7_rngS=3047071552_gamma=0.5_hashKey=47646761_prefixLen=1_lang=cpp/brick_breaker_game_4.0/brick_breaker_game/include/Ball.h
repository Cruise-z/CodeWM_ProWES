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

  // Set the position of the ball
  void setPosition(int x, int y);

  // Get the x position of the ball
  int getX() const;

  // Get the y position of the ball
  int getY() const;

  // Set the velocity of the ball
  void setVelocity(int dx, int dy);

  // Get the x velocity of the ball
  int getDX() const;

  // Get the y velocity of the ball
  int getDY() const;

 private:
  // Ball position
  int x_;
  int y_;

  // Ball velocity
  int dx_;
  int dy_;
};

#endif  // INCLUDE_BALL_H_