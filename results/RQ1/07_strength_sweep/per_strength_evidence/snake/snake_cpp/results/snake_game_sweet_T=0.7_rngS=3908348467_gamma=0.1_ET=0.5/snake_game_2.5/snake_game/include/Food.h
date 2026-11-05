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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include <utility>

/**
 * @brief Represents food in the game.
 * 
 * Food can be generated at random positions and consumed by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance at a default position.
   */
  Food();

  /**
   * @brief Generates food at a random position on the game map.
   * 
   * This method places the food at a position that does not overlap with
   * the snake's current position.
   */
  void generate();

  /**
   * @brief Consumes the food, removing it from the game.
   * 
   * This method is called when the snake moves to the food's position.
   */
  void consume();

  /**
   * @brief Gets the food's current position.
   * 
   * @return The position as a pair of integers (x, y).
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Checks if food is currently active (not consumed).
   * 
   * @return True if food exists, false otherwise.
   */
  bool is_active() const;

  /**
   * @brief Sets the food's position.
   * 
   * @param position The new position as a pair of integers (x, y).
   */
  void set_position(std::pair<int, int> position);

 private:
  /// The food's position on the game map
  std::pair<int, int> position_;
  
  /// Whether the food is currently active (visible and consumable)
  bool active_;
};

#endif  // INCLUDE_FOOD_H_