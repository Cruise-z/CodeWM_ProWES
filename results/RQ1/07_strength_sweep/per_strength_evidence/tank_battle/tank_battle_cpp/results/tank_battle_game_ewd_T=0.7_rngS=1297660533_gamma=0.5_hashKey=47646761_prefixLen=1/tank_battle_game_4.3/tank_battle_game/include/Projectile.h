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

#ifndef INCLUDE_PROJECTILE_H_
#define INCLUDE_PROJECTILE_H_

class Tank;  // Forward declaration to avoid circular dependency

class Projectile {
 public:
  // Default constructor initializes projectile at origin
  Projectile();

  // Constructor with initial position
  Projectile(int x, int y);

  // Move the projectile according to its direction
  void move();

  // Check if this projectile collides with a tank
  bool check_collision(const Tank& tank) const;

  // Set the direction of the projectile
  void set_direction(int dx, int dy);

  // Set the position of the projectile
  void set_position(int x, int y);

  // Get the current x position of the projectile
  int get_x() const;

  // Get the current y position of the projectile
  int get_y() const;

 private:
  // Current x position of the projectile
  int x_;

  // Current y position of the projectile
  int y_;

  // Direction vector of the projectile
  int dx_;
  int dy_;
};

#endif  // INCLUDE_PROJECTILE_H_