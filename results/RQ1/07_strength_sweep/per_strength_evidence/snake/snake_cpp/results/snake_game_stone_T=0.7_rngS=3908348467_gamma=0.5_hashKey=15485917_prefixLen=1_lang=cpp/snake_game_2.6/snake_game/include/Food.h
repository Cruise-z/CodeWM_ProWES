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

#include <vector>
#include <cstdint>
#include <random>

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food items at random locations on the game map.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a random position on the game map.
   * 
   * @param map_width Width of the game map.
   * @param map_height Height of the game map.
   */
  Food(std::int32_t map_width, std::int32_t map_height);

  /**
   * @brief Generates a new food item at a random position.
   * 
   * Places the food at a random location on the game map, ensuring it
   * does not appear on top of the snake's body.
   * 
   * @param snake_positions Vector of current snake positions to avoid.
   * @param map_width Width of the game map.
   * @param map_height Height of the game map.
   */
  void generate(const std::vector<std::vector<std::int32_t>>& snake_positions,
                std::int32_t map_width,
                std::int32_t map_height);

  /**
   * @brief Gets the current position of the food.
   * 
   * @return const std::vector<std::int32_t>& Reference to the food position vector.
   */
  const std::vector<std::int32_t>& get_position() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

  /**
   * @brief Marks the food as consumed.
   * 
   * This method is called when the snake eats the food.
   */
  void consume();

 private:
  // Position of the food item
  std::vector<std::int32_t> position_;
  
  // Flag indicating if the food has been consumed
  bool consumed_;
  
  // Random number generator for positioning
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_