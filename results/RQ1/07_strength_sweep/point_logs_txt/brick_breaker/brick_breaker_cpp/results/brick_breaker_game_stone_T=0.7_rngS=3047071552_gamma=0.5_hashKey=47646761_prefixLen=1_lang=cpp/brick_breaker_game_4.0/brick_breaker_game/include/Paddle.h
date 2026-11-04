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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

class Paddle {
 public:
  // Default constructor
  Paddle();

  // Move the paddle according to its current direction
  void move();

  // Set the position of the paddle
  void setPosition(int x, int y);

  // Get the x position of the paddle
  int getX() const;

  // Get the y position of the paddle
  int getY() const;

  // Set the direction of the paddle
  void setDirection(int direction);

  // Get the direction of the paddle
  int getDirection() const;

 private:
  // Paddle position
  int x_;
  int y_;

  // Paddle direction (-1 for left, 0 for no move, 1 for right)
  int direction_;
};

#endif  // INCLUDE_PADDLE_H_