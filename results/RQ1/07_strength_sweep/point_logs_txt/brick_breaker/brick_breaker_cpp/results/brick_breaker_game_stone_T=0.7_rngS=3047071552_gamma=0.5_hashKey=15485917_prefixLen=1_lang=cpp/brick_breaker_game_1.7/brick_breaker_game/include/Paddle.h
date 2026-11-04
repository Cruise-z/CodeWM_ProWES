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

  // Move the paddle according to its current velocity
  void move();

  // Set the paddle's position
  void setPosition(int x, int y);

  // Set the paddle's velocity
  void setVelocity(int dx, int dy);

  // Get the paddle's current x position
  int getX() const;

  // Get the paddle's current y position
  int getY() const;

  // Get the paddle's x velocity
  int getDx() const;

  // Get the paddle's y velocity
  int getDy() const;

 private:
  // Paddle position
  int x_;
  int y_;

  // Paddle velocity
  int dx_;
  int dy_;
};

#endif  // INCLUDE_PADDLE_H_