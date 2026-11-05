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
 * 
 * This class handles the brick's position and state (whether it's destroyed or not).
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and status.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * 
   * @return true if the brick was successfully destroyed.
   * @return false if the brick was already destroyed.
   */
  bool destroy();

  /**
   * @brief Check if the brick is destroyed.
   * 
   * @return true if the brick is destroyed.
   * @return false if the brick is still intact.
   */
  bool isDestroyed() const;

  /**
   * @brief Get the current X position of the brick.
   * 
   * @return float The X coordinate of the brick.
   */
  float getPositionX() const;

  /**
   * @brief Get the current Y position of the brick.
   * 
   * @return float The Y coordinate of the brick.
   */
  float getPositionY() const;

  /**
   * @brief Set the position of the brick.
   * 
   * @param x The new X coordinate.
   * @param y The new Y coordinate.
   */
  void setPosition(float x, float y);

 private:
  float x_;           ///< The X coordinate of the brick.
  float y_;           ///< The Y coordinate of the brick.
  bool destroyed_;    ///< Whether the brick has been destroyed.
};

#endif  // INCLUDE_BRICK_H_