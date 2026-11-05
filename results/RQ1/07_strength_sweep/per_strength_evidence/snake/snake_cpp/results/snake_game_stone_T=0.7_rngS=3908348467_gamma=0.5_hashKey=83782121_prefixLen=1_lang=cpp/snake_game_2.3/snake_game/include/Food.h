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
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the position of the food item and provides
 * functionality for generating new food at random locations within the game map.
 */
class Food {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position. The actual position
   * will be set by the generate method.
   */
  Food();

  /**
   * @brief Generates new food at a random location on the game map.
   * 
   * Places the food at a new position that does not overlap with the snake's body.
   * This method should be called when the snake consumes the current food item.
   */
  void generate();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates where the food is currently located
   */
  Position get_position() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise
   */
  bool is_consumed() const;

  /**
   * @brief Marks the food as consumed.
   * 
   * Called when the snake moves to the food's position.
   */
  void consume();

 private:
  Position position_;     ///< The current position of the food
  bool consumed_;         ///< Flag indicating whether the food has been consumed
};

#endif  // INCLUDE_FOOD_H_