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
  int x_;      // X coordinate of the ball's center
  int y_;      // Y coordinate of the ball's center
  int dx_;     // X velocity
  int dy_;     // Y velocity
  int radius_; // Radius of the ball

 public:
  // Constructor with default values
  explicit Ball(int x = 0, int y = 0, int dx = 0, int dy = 0, int radius = 5);

  // Move the ball according to its velocity
  void move();

  // Getters
  int get_x() const;
  int get_y() const;
  int get_dx() const;
  int get_dy() const;
  int get_radius() const;

  // Setters
  void set_x(int x);
  void set_y(int y);
  void set_dx(int dx);
  void set_dy(int dy);
  void set_radius(int radius);
};

#endif  // INCLUDE_BALL_H_