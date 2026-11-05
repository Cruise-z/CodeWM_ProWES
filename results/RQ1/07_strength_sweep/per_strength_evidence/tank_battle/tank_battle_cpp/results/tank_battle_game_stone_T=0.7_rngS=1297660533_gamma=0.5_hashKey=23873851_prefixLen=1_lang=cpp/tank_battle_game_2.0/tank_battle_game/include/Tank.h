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

/// @brief Tank entity in the game
class Tank {
 public:
  /// @brief Construct a new Tank object at position (0, 0)
  Tank();

  /// @brief Move the tank by dx, dy units
  /// @param dx horizontal displacement
  /// @param dy vertical displacement
  void move(int dx, int dy);

  /// @brief Fire a projectile from the tank's current position
  /// @return Projectile object fired from the tank
  class Projectile fire();

  /// @brief Get the current x position of the tank
  /// @return x coordinate
  int get_x() const;

  /// @brief Get the current y position of the tank
  /// @return y coordinate
  int get_y() const;

 private:
  /// @brief Current x position of the tank
  int x_;

  /// @brief Current y position of the tank
  int y_;
};

#endif  // INCLUDE_TANK_H_