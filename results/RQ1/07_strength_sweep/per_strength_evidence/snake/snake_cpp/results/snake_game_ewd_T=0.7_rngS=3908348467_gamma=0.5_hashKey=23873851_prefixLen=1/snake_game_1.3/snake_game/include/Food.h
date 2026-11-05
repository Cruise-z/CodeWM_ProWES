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

#include "Snake.h"
#include <utility>
#include <random>

/**
 * @brief Represents a point on the game grid.
 */
using Point = std::pair<int, int>;

/**
 * @brief Food class represents the food items in the Snake game.
 * 
 * This class handles the generation and consumption of food items.
 * It ensures that food is placed at valid positions on the game map
 * and can be consumed by the snake according to game rules.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object.
   * 
   * Initializes the food with a default position and generates the first food item.
   */
  Food();

  /**
   * @brief Destroy the Food object.
   */
  ~Food() = default;

  /**
   * @brief Generate a new food item at a random valid position.
   * 
   * This method places food at a location that does not overlap with
   * the snake's current body positions.
   * 
   * @param snake The snake instance to avoid placing food on its body.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void generate(const Snake& snake, int map_width, int map_height);

  /**
   * @brief Consume the current food item.
   * 
   * Marks the current food as eaten and prepares for generating new food.
   * This method is typically called when the snake head occupies the same
   * position as the food.
   */
  void consume();

  /**
   * @brief Get the current position of the food.
   * 
   * @return Point The coordinates of the current food item.
   */
  Point get_position() const;

  /**
   * @brief Check if there is currently food on the map.
   * 
   * @return true if food exists, false otherwise.
   */
  bool is_available() const;

 private:
  // Current position of the food item
  Point position_;
  
  // Flag indicating whether food is currently available
  bool is_available_;
  
  // Random number generator for positioning food
  std::mt19937 rng_;
  
  // Default food position (invalid until generated)
  static const Point kInvalidPosition_;
};

#endif  // INCLUDE_FOOD_H_