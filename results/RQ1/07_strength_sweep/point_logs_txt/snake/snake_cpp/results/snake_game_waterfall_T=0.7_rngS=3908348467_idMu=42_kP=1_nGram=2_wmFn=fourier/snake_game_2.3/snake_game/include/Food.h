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
 * @brief Food class represents the food item in the game.
 *
 * This class manages the food's position and provides methods for
 * generating new food items and consuming them.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object.
   *
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generate a new food item at a random position.
   *
   * Places the food at a new location within the game map boundaries.
   * 
   * @param max_x Maximum x coordinate for food placement.
   * @param max_y Maximum y coordinate for food placement.
   */
  void Generate(int max_x, int max_y);

  /**
   * @brief Consume the current food item.
   *
   * Marks the food as consumed, typically called when the snake eats it.
   */
  void Consume();

  /**
   * @brief Get the current position of the food.
   *
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Check if the food is currently active (not consumed).
   *
   * @return true if the food is active, false otherwise.
   */
  bool IsActive() const;

 private:
  /// The position of the food item
  std::pair<int, int> position_;

  /// Whether the food is currently active (visible and consumable)
  bool active_;
};

#endif  // INCLUDE_FOOD_H_