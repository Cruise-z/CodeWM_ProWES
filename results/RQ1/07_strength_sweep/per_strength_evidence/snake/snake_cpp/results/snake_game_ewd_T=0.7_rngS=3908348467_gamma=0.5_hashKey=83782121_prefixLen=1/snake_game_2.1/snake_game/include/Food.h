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

#include "Map.h"
#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides methods to generate new food at random locations and
 * to consume existing food when the snake interacts with it.
 */
class Food {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position or generates
   * the first piece of food for the game.
   */
  Food();

  /**
   * @brief Generates new food at a random valid position on the map.
   * 
   * This method places food at a location that does not overlap
   * with the snake's body or other obstacles.
   * 
   * @param map Reference to the game map to determine valid positions
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed, typically called when the snake
   * collides with the food item. After consumption, new food
   * should be generated.
   */
  void consume();

  /**
   * @brief Checks if food is currently available.
   * 
   * @return true if food exists and hasn't been consumed yet
   * @return false if food has been consumed
   */
  bool is_available() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates where the food is currently located
   */
  Position get_position() const;

 private:
  /// @brief The position of the food on the game map
  Position position_;

  /// @brief Flag indicating whether food is currently available
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_