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
 *        Handles brick position and destruction logic.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position (0, 0) and intact status.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * 
   * @return true if brick was successfully destroyed
   * @return false if brick was already destroyed
   */
  bool destroy();

  /**
   * @brief Check if the brick is still intact.
   * 
   * @return true if brick is intact
   * @return false if brick has been destroyed
   */
  bool isIntact() const;

  /**
   * @brief Get the current X position of the brick.
   * 
   * @return int The X coordinate of the brick
   */
  int getPositionX() const;

  /**
   * @brief Get the current Y position of the brick.
   * 
   * @return int The Y coordinate of the brick
   */
  int getPositionY() const;

  /**
   * @brief Set the position of the brick.
   * 
   * @param x The new X coordinate
   * @param y The new Y coordinate
   */
  void setPosition(int x, int y);

 private:
  int x_;           ///< Current X position of the brick
  int y_;           ///< Current Y position of the brick
  bool intact_;     ///< Whether the brick is still intact
};

#endif  // INCLUDE_BRICK_H_