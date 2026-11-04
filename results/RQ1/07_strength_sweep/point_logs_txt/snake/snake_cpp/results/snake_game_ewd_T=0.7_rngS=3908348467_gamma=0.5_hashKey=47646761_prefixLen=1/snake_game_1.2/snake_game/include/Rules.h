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
 * @brief Represents the game rules and state transitions.
 * 
 * This class encapsulates all the game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to the game components.
   * 
   * @param snake Reference to the snake entity.
   * @param food Reference to the food entity.
   * @param map Reference to the game map.
   */
  Rules(Snake& snake, Food& food, Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the boundaries.
   * 
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision() const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @return true if food was consumed, false otherwise.
   */
  bool check_food_consumption() const;

  /**
   * @brief Updates the game state based on the current rules.
   * 
   * This method handles the logic for growing the snake when food is eaten
   * and generating new food after consumption.
   */
  void update_game_state();

 private:
  Snake& snake_;  //!< Reference to the snake entity
  Food& food_;    //!< Reference to the food entity
  Map& map_;      //!< Reference to the game map
};

#endif  // INCLUDE_RULES_H_