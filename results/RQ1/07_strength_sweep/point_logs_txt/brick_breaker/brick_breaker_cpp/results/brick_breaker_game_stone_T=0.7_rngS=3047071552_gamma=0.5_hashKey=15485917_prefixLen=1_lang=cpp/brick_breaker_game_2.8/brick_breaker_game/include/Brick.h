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
 *        Handles brick state (alive/destroyed).
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object in an alive state.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * @return std::string Status message indicating successful destruction.
   */
  std::string destroy();

  /**
   * @brief Check if the brick is still alive.
   * @return true if the brick is alive, false otherwise.
   */
  bool isAlive() const;

 private:
  bool is_alive_;  ///< State of the brick (true if alive, false if destroyed)
};

#endif  // INCLUDE_BRICK_H_