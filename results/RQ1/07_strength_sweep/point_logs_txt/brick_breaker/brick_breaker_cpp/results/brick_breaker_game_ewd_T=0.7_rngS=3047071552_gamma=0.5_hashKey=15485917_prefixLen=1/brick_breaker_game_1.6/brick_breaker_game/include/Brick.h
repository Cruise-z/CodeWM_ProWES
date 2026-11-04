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
 * @brief Brick entity class representing a breakable brick in the game.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and alive status.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   */
  void destroy();

  /**
   * @brief Check if the brick is still alive.
   * @return true if the brick is alive, false otherwise.
   */
  bool isAlive() const;

  /**
   * @brief Get the current position of the brick.
   * @return std::pair<int, int> The x and y coordinates of the brick.
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Set the position of the brick.
   * @param x The x coordinate.
   * @param y The y coordinate.
   */
  void setPosition(int x, int y);

 private:
  std::pair<int, int> position_;  ///< Current position of the brick
  bool is_alive_;                 ///< Whether the brick is currently alive
  static constexpr int kWidth_ = 60;   ///< Width of the brick
  static constexpr int kHeight_ = 20;  ///< Height of the brick
};

#endif  // INCLUDE_BRICK_H_