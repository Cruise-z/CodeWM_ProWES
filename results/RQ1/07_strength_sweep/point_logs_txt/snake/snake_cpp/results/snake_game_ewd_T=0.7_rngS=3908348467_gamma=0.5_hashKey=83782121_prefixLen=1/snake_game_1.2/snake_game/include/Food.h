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
 * @brief Represents the food entity in the game.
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
   * Initializes the food at a default position.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * This method places the food at a location that is not occupied by the snake
   * and within the bounds of the game map.
   * 
   * @param map Reference to the game map to ensure valid positioning
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as eaten. After consumption, Generate() should be called
   * to place a new food item.
   */
  void Consume();

  /**
   * @brief Checks if food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise
   */
  bool IsConsumed() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food
   */
  Position GetPosition() const;

 private:
  /// @brief The position of the food on the game map
  Position position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_