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
#include <utility>

/**
 * @brief Implements the game rules and state transitions for the snake game.
 * 
 * The Rules class contains all the business logic for determining game state,
 * collision detection, and food consumption events.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to game components.
   * 
   * @param snake Reference to the snake entity
   * @param food Reference to the food item
   * @param map Reference to the game map
   */
  Rules(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines if the snake's head position is invalid (out of bounds or 
   * collides with its own body).
   * 
   * @return bool True if a collision occurred, false otherwise
   */
  bool check_collision() const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @return bool True if food was consumed, false otherwise
   */
  bool check_food_consumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules such as growing the snake when food is consumed
   * and generating new food.
   */
  void update_game_state();

 private:
  const Snake& snake_;  ///< Reference to the snake entity
  const Food& food_;    ///< Reference to the food item
  const Map& map_;      ///< Reference to the game map
  
  static constexpr int kDefaultScore = 0;  ///< Default initial score
  int score_;                              ///< Current game score
};

#endif  // INCLUDE_RULES_H_