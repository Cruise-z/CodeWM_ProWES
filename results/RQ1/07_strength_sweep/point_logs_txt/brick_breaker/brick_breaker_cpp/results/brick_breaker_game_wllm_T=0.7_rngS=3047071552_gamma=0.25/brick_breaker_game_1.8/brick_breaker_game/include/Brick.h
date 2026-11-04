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
 * @brief Represents a brick in the Pong game.
 *        Handles brick position and destruction state.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position.
   */
  Brick();

  /**
   * @brief Destroy the Brick object
   */
  ~Brick();

  /**
   * @brief Destroy the brick.
   * 
   * @return std::string Status message
   */
  std::string destroy();

  /**
   * @brief Set the position of the brick.
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the current X position of the brick.
   * 
   * @return int X position
   */
  int getX() const;

  /**
   * @brief Get the current Y position of the brick.
   * 
   * @return int Y position
   */
  int getY() const;

  /**
   * @brief Get the width of the brick.
   * 
   * @return int Width
   */
  int getWidth() const;

  /**
   * @brief Get the height of the brick.
   * 
   * @return int Height
   */
  int getHeight() const;

  /**
   * @brief Check if the brick is destroyed.
   * 
   * @return true if destroyed
   * @return false if not destroyed
   */
  bool isDestroyed() const;

 private:
  // Brick position
  int x_;
  int y_;
  
  // Brick dimensions
  static constexpr int kWidth = 80;
  static constexpr int kHeight = 30;
  
  // Destruction state
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_