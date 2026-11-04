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
#include <random>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the generation and consumption of food items
 * that the snake can eat to grow and increase its score.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a random position on the game map.
   * 
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  Food(int map_width, int map_height);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * Ensures the new food position does not overlap with the snake's body.
   * 
   * @param snake The current snake object to avoid overlapping with.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void generate(const std::vector<std::pair<int, int>>& snake_body,
                int map_width,
                int map_height);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed and prepares for generating new food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The coordinates of the food item.
   */
  const std::pair<int, int>& get_position() const;

  /**
   * @brief Checks if food is currently available.
   * 
   * @return True if food exists, false otherwise.
   */
  bool is_available() const;

 private:
  /// @brief The current position of the food item.
  std::pair<int, int> position_;
  
  /// @brief Flag indicating whether food is currently available.
  bool is_available_;
  
  /// @brief Random number generator for food positioning.
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_