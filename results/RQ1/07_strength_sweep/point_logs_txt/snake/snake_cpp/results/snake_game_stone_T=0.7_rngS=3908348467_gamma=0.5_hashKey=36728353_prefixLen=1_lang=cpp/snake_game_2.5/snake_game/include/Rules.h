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

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, collision detection, and food consumption.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake object to check for collisions.
   * @param map The map object defining the game boundaries.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake object to check for food consumption.
   * @param food The food object to check against.
   * @return bool True if the snake head is at the same position as the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for growing the snake when food is consumed
   * and generating new food after consumption.
   * 
   * @param snake The snake object to potentially grow.
   * @param food The food object to potentially consume.
   * @param map The map object to use for generating new food positions.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void update_game_state(Snake* snake, Food* food, const Map& map, int map_width, int map_height);

 private:
  /// Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_