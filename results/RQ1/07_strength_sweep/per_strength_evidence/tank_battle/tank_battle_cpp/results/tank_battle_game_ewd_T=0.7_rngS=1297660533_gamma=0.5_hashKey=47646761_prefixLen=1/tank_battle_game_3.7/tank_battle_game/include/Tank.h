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

#ifndef INCLUDE_TANK_H_
#define INCLUDE_TANK_H_

class Tank {
 public:
  // Default constructor initializes tank at origin
  Tank();

  // Move the tank by dx and dy
  void move(int dx, int dy);

  // Fire a projectile from the tank's position
  // Returns a new projectile at the tank's current position
  class Projectile fire();

  // Get the x-coordinate of the tank's position
  int get_x() const;

  // Get the y-coordinate of the tank's position
  int get_y() const;

 private:
  // Tank's current x-coordinate
  int x_;

  // Tank's current y-coordinate
  int y_;
};

#endif  // INCLUDE_TANK_H_