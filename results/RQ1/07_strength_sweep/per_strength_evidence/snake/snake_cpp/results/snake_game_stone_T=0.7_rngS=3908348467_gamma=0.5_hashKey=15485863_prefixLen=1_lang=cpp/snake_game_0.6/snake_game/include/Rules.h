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
 * @brief Contains game rules and state transition logic.
 * 
 * This class encapsulates all the business logic for the game rules,
 * including collision detection, food consumption checks, and game state updates.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules object.
   * 
   * @param map The game map to apply rules to.
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on the current conditions.
   * 
   * This method should be called after each game tick to update the game state
   * according to the defined rules.
   * 
   * @param snake The snake whose state needs updating.
   * @param food The food whose state needs updating.
   * @param score Reference to the score variable to update.
   * @return true if the game should continue, false if the game is over.
   */
  bool update_game_state(Snake& snake, Food& food, std::int32_t& score) const;

 private:
  /// The game map used for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_