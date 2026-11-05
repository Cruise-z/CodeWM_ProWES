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
  int x_;          // X coordinate of the ball's position
  int y_;          // Y coordinate of the ball's position
  int dx_;         // X direction velocity
  int dy_;         // Y direction velocity
  static constexpr int kDefaultX = 400;   // Default X position
  static constexpr int kDefaultY = 300;   // Default Y position
  static constexpr int kDefaultDx = 2;    // Default X velocity
  static constexpr int kDefaultDy = 2;    // Default Y velocity

 public:
  // Constructor with default values
  Ball(int x = kDefaultX, int y = kDefaultY, int dx = kDefaultDx, int dy = kDefaultDy);

  // Move the ball according to its velocity
  void move();

  // Getters for position
  int getPositionX() const;
  int getPositionY() const;

  // Setters for position
  void setPosition(int x, int y);

  // Getters for velocity
  int getVelocityX() const;
  int getVelocityY() const;

  // Setters for velocity
  void setVelocity(int dx, int dy);
};

#endif  // INCLUDE_BALL_H_