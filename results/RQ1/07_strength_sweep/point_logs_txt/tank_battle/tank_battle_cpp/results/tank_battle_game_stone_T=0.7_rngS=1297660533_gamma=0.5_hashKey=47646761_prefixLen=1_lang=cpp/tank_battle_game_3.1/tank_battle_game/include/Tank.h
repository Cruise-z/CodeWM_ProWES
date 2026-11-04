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

class Projectile;

class Tank {
 public:
  // Default constructor
  Tank();

  // Move the tank (implementation would depend on game requirements)
  void move();

  // Fire a projectile from the tank
  Projectile* fire();

 private:
  // Tank position coordinates
  int x_position_;
  int y_position_;

  // Tank direction (in degrees)
  int direction_;
};

#endif  // INCLUDE_TANK_H_