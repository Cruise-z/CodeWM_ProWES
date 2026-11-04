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
   * @brief Constructs a new Food instance.
   */
  Food();

  /**
   * @brief Generates food at a random position.
   * 
   * The position is chosen within the game map boundaries.
   */
  void generate();

  /**
   * @brief Consumes the food, removing it from the game.
   * 
   * This method should be called when the snake eats the food.
   */
  void consume();

  /**
   * @brief Sets the food's position.
   * 
   * @param position The new position as (x, y) coordinates.
   */
  void SetPosition(const std::pair<int, int>& position);

  /**
   * @brief Gets the food's current position.
   * 
   * @return The current position as (x, y) coordinates.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return true if the food is active, false otherwise.
   */
  bool IsActive() const;

 private:
  // Position of the food as (x, y) coordinates
  std::pair<int, int> position_;
  
  // Flag indicating whether the food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_