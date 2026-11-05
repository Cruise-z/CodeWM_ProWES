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

class Map;  // Forward declaration

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them when the snake eats.
 */
class Food {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position. The actual position
   * will be set by the Generate method.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * Places the food at a random position that is not occupied by the snake
   * or other obstacles. This method should be called when food needs to be
   * replenished after being consumed.
   * 
   * @param map Reference to the game map to ensure valid positioning
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed, typically called when the snake's head
   * occupies the same position as the food. After consumption, a new
   * food item should be generated.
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
   * @return true if the food is active and available, false otherwise
   */
  bool IsActive() const;

 private:
  /// @brief Current position of the food item
  Position position_;

  /// @brief Flag indicating whether the food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_