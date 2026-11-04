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
  /// @brief Default constructor
  Tank();

  /// @brief Move the tank by the specified offset
  /// @param dx horizontal offset
  /// @param dy vertical offset
  void move(int dx, int dy);

  /// @brief Fire a projectile from the tank
  /// @return true if successful, false otherwise
  bool fire();

  /// @brief Get the current position of the tank
  /// @return position as a struct with x and y coordinates
  struct Position {
    int x = 0;
    int y = 0;
  } get_position() const;

 private:
  /// @brief Current position of the tank
  Position position_;
};

#endif  // INCLUDE_TANK_H_