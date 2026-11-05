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
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class handles the generation and consumption of food items
 * that the snake can eat to grow longer.
 */
class Food {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * This method places the food at a new location, typically after
   * it has been consumed by the snake.
   */
  void Generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as eaten and prepares for generating a new one.
   * Typically called when the snake's head occupies the same position
   * as the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The current position of the food item
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return true if the food exists and hasn't been consumed yet
   * @return false if the food has been consumed
   */
  bool IsActive() const;

 private:
  /// @brief The position of the food item
  Position position_;

  /// @brief Flag indicating whether the food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_