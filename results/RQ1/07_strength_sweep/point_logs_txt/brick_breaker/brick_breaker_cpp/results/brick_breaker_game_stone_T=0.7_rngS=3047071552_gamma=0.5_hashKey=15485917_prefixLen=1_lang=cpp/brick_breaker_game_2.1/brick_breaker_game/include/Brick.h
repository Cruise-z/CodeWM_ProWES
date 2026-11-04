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
 * @brief Brick class represents a breakable brick in the game.
 * 
 * This class encapsulates the properties and behaviors of a brick in the Pong game,
 * including its state (alive/destroyed) and destruction logic.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object.
   * 
   * Initializes the brick as alive at default position (0, 0).
   */
  Brick();

  /**
   * @brief Destroy the Brick object.
   */
  ~Brick();

  /**
   * @brief Check if the brick is currently alive.
   * 
   * @return true If the brick has not been destroyed.
   * @return false If the brick has been destroyed.
   */
  bool isAlive() const;

  /**
   * @brief Destroy the brick.
   * 
   * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
   */
  void destroy();

 private:
  bool is_alive_;  ///< State indicating whether the brick is alive or destroyed
};

#endif  // INCLUDE_BRICK_H_