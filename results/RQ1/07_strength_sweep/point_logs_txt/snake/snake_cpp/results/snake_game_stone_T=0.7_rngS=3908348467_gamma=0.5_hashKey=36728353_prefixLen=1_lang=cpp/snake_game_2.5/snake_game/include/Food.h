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
#include <random>

/**
 * @brief Represents the food item in the game.
 * 
 * The food can be generated at random positions on the game map
 * and can be consumed by the snake, triggering growth.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position and state.
   */
  Food();

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * The new food position is chosen randomly, ensuring it does not
   * overlap with the snake's current body positions.
   * 
   * @param snake The snake object to avoid placing food on top of.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void generate(const Snake& snake, int map_width, int map_height);

  /**
   * @brief Consumes the food, making it disappear.
   * 
   * This method is called when the snake eats the food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food.
   */
  Position get_position() const;

  /**
   * @brief Checks if the food is currently active (visible and consumable).
   * 
   * @return bool True if the food is active, false otherwise.
   */
  bool is_active() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param pos The new position for the food.
   */
  void set_position(const Position& pos);

 private:
  /// The position of the food on the game grid
  Position position_;
  
  /// Indicates whether the food is currently visible and can be eaten
  bool active_;
  
  /// Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_