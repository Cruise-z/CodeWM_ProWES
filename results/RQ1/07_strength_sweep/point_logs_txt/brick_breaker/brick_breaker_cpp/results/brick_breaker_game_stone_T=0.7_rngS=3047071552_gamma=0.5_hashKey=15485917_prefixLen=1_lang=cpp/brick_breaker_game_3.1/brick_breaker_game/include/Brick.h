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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <utility>

/**
 * @brief Represents a brick in the Pong game.
 *        Handles brick position and state (alive/dead).
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and alive state.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * @return std::string Status message
   */
  std::string destroy();

  /**
   * @brief Set the position of the brick.
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current position of the brick.
   * @return std::pair<int, int> Pair of (x, y) coordinates
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Check if the brick is still alive.
   * @return true if the brick is alive, false otherwise
   */
  bool isAlive() const;

 private:
  std::pair<int, int> position_;  ///< Current position of the brick (x, y)
  bool is_alive_;                 ///< Whether the brick is currently alive
  static constexpr int kWidth_ = 60;   ///< Width of the brick
  static constexpr int kHeight_ = 20;  ///< Height of the brick
};

#endif  // INCLUDE_BRICK_H_