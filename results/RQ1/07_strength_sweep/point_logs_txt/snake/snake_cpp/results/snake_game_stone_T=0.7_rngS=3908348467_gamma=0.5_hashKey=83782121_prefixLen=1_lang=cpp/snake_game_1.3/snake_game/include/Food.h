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
 * The Food class manages the position of the food item and provides
 * functionality for generating new food at random locations and consuming
 * the current food item.
 */
class Food {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position. The actual position
   * should be set by calling Generate() before using the food.
   */
  Food();

  /**
   * @brief Generates new food at a random location.
   * 
   * Places the food at a new random position within the game boundaries.
   * This method should be called when the snake consumes the current food
   * or when initializing the game.
   */
  void Generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as consumed. After calling this method,
   * Generate() should be called to place new food.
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
   * @return true if the food is active and visible on the game map
   * @return false if the food has been consumed
   */
  bool IsActive() const;

 private:
  /// @brief The current position of the food
  Position position_;
  
  /// @brief Flag indicating whether the food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_