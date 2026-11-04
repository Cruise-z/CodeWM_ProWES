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

/// @brief Represents a tank entity in the game
class Tank {
 public:
  /// @brief Construct a new Tank object
  Tank();

  /// @brief Move the tank
  void move();

  /// @brief Fire a projectile from the tank
  void fire();

 private:
  /// @brief The position of the tank
  int x_position_;
  
  /// @brief The direction the tank is facing (in degrees)
  int direction_;
};

#endif  // INCLUDE_TANK_H_