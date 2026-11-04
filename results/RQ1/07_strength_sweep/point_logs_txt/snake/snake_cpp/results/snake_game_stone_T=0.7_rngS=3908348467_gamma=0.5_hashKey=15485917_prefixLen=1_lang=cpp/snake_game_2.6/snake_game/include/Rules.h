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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include <vector>
#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game outcomes, checking collisions, and managing game state transitions.
 * It operates on the current state of the snake, food, and map to enforce
 * the rules of the Snake game.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to the game components
   * that it will operate on.
   * 
   * @param snake Reference to the snake object.
   * @param food Reference to the food object.
   * @param map Reference to the map object.
   */
  Rules(Snake& snake, Food& food, Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * collision with its own body or the map edges.
   * 
   * @return bool True if a collision occurred, false otherwise.
   */
  bool check_collision() const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * This method compares the snake's head position with the food position
   * to determine if the snake has eaten the food.
   * 
   * @return bool True if food was consumed, false otherwise.
   */
  bool check_food_consumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the appropriate rule actions based on whether
   * the snake has collided or consumed food. It may cause the snake to grow
   * or end the game.
   * 
   * @param snake_positions Vector of current snake positions to avoid during food generation.
   * @param map_width Width of the game map.
   * @param map_height Height of the game map.
   * @return bool True if the game should continue, false if it's over.
   */
  bool update_game_state(
      const std::vector<std::vector<std::int32_t>>& snake_positions,
      std::int32_t map_width,
      std::int32_t map_height);

 private:
  // References to game components
  Snake& snake_;
  Food& food_;
  Map& map_;
};

#endif  // INCLUDE_RULES_H_