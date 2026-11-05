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

/**
 * @brief Represents a brick in the game.
 *        Handles brick position and destruction state.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position (0, 0) and destroyed state false.
   */
  Brick();

  /**
   * @brief Set the position of the brick.
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(float x, float y);

  /**
   * @brief Get the current X position of the brick.
   * 
   * @return float X coordinate
   */
  float getPositionX() const;

  /**
   * @brief Get the current Y position of the brick.
   * 
   * @return float Y coordinate
   */
  float getPositionY() const;

  /**
   * @brief Check if the brick is destroyed.
   * 
   * @return bool True if brick is destroyed
   */
  bool isDestroyed() const;

  /**
   * @brief Destroy the brick.
   * 
   * @return bool True if destruction was successful
   */
  bool destroy();

 private:
  float x_;           ///< X coordinate of the brick
  float y_;           ///< Y coordinate of the brick
  bool destroyed_;    ///< Destruction state of the brick
};

#endif  // INCLUDE_BRICK_H_