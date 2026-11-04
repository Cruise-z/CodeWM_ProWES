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
 * This class handles the generation and consumption of food items.
 */
class Food {
 public:
  /// @brief A type alias for a 2D coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food object.
   * 
   * Initializes the food at a default position.
   */
  Food();

  /**
   * @brief Generates new food at a random position.
   * 
   * This method places the food at a new location, typically after
   * consumption or at game start.
   */
  void Generate();

  /**
   * @brief Consumes the food.
   * 
   * Marks the food as consumed. Typically called when the snake
   * interacts with the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food item.
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food is currently active/visible.
   * 
   * @return bool True if the food is active, false otherwise.
   */
  bool IsActive() const;

  /**
   * @brief Sets the current position of the food.
   * 
   * @param position The new position for the food.
   */
  void SetPosition(const Position& position);

 private:
  /// @brief The current position of the food.
  Position position_;

  /// @brief Flag indicating whether the food is currently active.
  bool active_;
};

#endif  // INCLUDE_FOOD_H_