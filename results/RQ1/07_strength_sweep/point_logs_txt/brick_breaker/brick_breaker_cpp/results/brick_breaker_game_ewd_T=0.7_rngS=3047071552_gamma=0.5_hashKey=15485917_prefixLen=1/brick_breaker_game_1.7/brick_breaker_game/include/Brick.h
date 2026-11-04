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
 * @brief Represents a brick in the game that can be destroyed
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and alive status
   */
  Brick();

  /**
   * @brief Destroy the brick
   */
  void destroy();

  /**
   * @brief Check if the brick is still alive
   * @return true if the brick is alive
   * @return false if the brick is destroyed
   */
  bool isAlive() const;

 private:
  bool is_alive_;  ///< Whether the brick is currently alive or destroyed
};

#endif  // INCLUDE_BRICK_H_