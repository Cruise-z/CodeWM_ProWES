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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the logic for determining game state,
 * collision detection, and food consumption. It acts as the game's
 * rule engine, making decisions based on the current state of the
 * snake, food, and map.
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
   * @brief Checks if the snake has collided with itself or the boundaries.
   * 
   * This method determines if the snake's head position is invalid,
   * either because it has hit the map boundaries or has collided with
   * its own body.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food item to check against.
   * @return true if the snake has eaten the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the appropriate state changes, such as
   * making the snake grow when food is consumed or ending the game
   * when a collision occurs.
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food whose state needs to be updated.
   * @param map The game map (used for boundary checks).
   * @return true if the game should continue, false if the game is over.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// Flag indicating whether the game is currently running
  bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_