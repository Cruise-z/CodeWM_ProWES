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
 * @brief Represents the food item in the game.
 * 
 * This class manages the food's position and provides functionality
 * for generating new food items and handling their consumption by the snake.
 */
class Food {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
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
   * being consumed by the snake or at the start of a new game.
   */
  void Generate();

  /**
   * @brief Consumes the food item.
   * 
   * This method is called when the snake successfully eats the food.
   * It marks the food as consumed and prepares it for regeneration.
   */
  void Consume();

  /**
   * @brief Checks if the food is currently consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food as a coordinate pair.
   */
  Position GetPosition() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param position The new position for the food.
   */
  void SetPosition(const Position& position);

 private:
  /// @brief The current position of the food item.
  Position position_;

  /// @brief Flag indicating whether the food has been consumed.
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_