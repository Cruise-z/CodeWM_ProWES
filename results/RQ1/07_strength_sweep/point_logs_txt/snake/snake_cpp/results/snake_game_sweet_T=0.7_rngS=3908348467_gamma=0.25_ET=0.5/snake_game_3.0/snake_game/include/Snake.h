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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <vector>
#include <utility>

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Constructor initializes the snake at the starting position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction Direction to move ('U', 'D', 'L', 'R')
  void Move(char direction);

  /// @brief Makes the snake grow by adding a new segment
  void Grow();

  /// @brief Gets the current positions of all snake segments
  /// @return Vector of coordinate pairs representing snake segments
  const std::vector<std::pair<int, int>>& GetPosition() const;

 private:
  /// @brief Vector storing the positions of all snake segments
  std::vector<std::pair<int, int>> segments_;
};

#endif  // INCLUDE_SNAKE_H_