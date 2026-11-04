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

class Projectile {
 public:
  // Default constructor
  Projectile();

  // Move the projectile
  void move();

  // Check for collision with other objects
  bool check_collision();

 private:
  // Projectile position coordinates
  int x_position_;
  int y_position_;

  // Projectile velocity (pixels per frame)
  int velocity_x_;
  int velocity_y_;

  // Whether the projectile is active (in flight)
  bool active_;
};

#endif  // INCLUDE_PROJECTILE_H_