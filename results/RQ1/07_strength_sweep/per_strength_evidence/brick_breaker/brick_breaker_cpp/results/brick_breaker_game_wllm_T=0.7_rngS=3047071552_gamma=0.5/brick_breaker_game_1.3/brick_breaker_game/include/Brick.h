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
 * @brief Represents a brick entity in the game.
 * 
 * This class encapsulates the properties and behaviors of a brick,
 * including its position and destruction state.
 */
class Brick {
 public:
  /**
   * @brief Constructs a new Brick object with default position and alive state.
   */
  Brick();

  /**
   * @brief Destroys the brick.
   * 
   * This method marks the brick as destroyed, making it no longer active in the game.
   */
  void destroy();

  /**
   * @brief Sets the position of the brick.
   * 
   * @param x The x-coordinate of the brick's position.
   * @param y The y-coordinate of the brick's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the current x-coordinate of the brick's position.
   * 
   * @return The x-coordinate of the brick's position.
   */
  int getPositionX() const;

  /**
   * @brief Gets the current y-coordinate of the brick's position.
   * 
   * @return The y-coordinate of the brick's position.
   */
  int getPositionY() const;

  /**
   * @brief Checks if the brick is still alive (not destroyed).
   * 
   * @return true if the brick is alive, false otherwise.
   */
  bool isAlive() const;

 private:
  int x_;      /**< The x-coordinate of the brick's position */
  int y_;      /**< The y-coordinate of the brick's position */
  bool alive_; /**< Indicates whether the brick is alive or destroyed */
  static constexpr int kWidth_ = 60;   /**< The width of the brick */
  static constexpr int kHeight_ = 20;  /**< The height of the brick */
};

#endif  // INCLUDE_BRICK_H_