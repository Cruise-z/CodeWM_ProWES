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
  // Constructor initializes projectile at given position
  explicit Projectile(int x = 0, int y = 0);

  // Move the projectile by dx and dy
  void move(int dx, int dy);

  // Check if the projectile collides with a target at given position
  bool check_collision(int target_x, int target_y) const;

  // Get the x-coordinate of the projectile's position
  int get_x() const;

  // Get the y-coordinate of the projectile's position
  int get_y() const;

 private:
  // Projectile's current x-coordinate
  int x_;

  // Projectile's current y-coordinate
  int y_;
};

#endif  // INCLUDE_PROJECTILE_H_