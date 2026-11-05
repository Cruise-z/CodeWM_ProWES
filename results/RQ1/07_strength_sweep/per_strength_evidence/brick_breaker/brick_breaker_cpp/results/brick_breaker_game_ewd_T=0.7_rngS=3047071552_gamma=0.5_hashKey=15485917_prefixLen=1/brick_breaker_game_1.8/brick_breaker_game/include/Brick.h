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

#include <string>

/**
 * @brief Brick entity in the game
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object
   */
  Brick();

  /**
   * @brief Destroy the brick
   * @return std::string Status message
   */
  std::string destroy();

  /**
   * @brief Check if the brick is alive
   * @return true if the brick is alive, false otherwise
   */
  bool isAlive() const;

  /**
   * @brief Set the position of the brick
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the X coordinate of the brick
   * @return int X coordinate
   */
  int getX() const;

  /**
   * @brief Get the Y coordinate of the brick
   * @return int Y coordinate
   */
  int getY() const;

 private:
  int x_;      ///< X coordinate of the brick
  int y_;      ///< Y coordinate of the brick
  bool alive_; ///< Whether the brick is alive or destroyed
  static constexpr int kDefaultWidth = 50;  ///< Default width of the brick
  static constexpr int kDefaultHeight = 20; ///< Default height of the brick
};

#endif  // INCLUDE_BRICK_H_