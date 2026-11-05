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
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them when the snake eats.
 */
class Food {
 public:
  /// @brief Type alias for position coordinates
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
   * Places the food at a new location on the game map, ensuring it doesn't
   * overlap with the snake's current position.
   */
  void Generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed, typically called when the snake eats it.
   * After consumption, a new food item should be generated.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates where the food is currently located
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise
   */
  bool IsConsumed() const;

 private:
  /// @brief The position of the food on the game map
  Position position_;
  
  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
  
  /// @brief Default starting position for the food
  static const Position kDefaultPosition;
};

#endif  // INCLUDE_FOOD_H_