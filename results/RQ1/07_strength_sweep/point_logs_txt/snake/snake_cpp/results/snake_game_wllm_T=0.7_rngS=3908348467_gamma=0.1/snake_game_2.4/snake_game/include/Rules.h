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

#include <utility>
#include <vector>

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * This class handles collision detection, food consumption checks,
 * and updates the game state accordingly.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * @param snake The snake to check for collisions.
   * @param map The game map to check boundaries against.
   * @return True if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * @param snake The snake to check.
   * @param food The food to check.
   * @return True if the snake has consumed the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * This method should be called after each move to determine if the game
   * should continue or end, and whether the snake should grow.
   * @param snake The snake whose state may change.
   * @param food The food that may be consumed.
   * @param map The game map.
   * @return True if the game should continue, false if the game is over.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  // Flag indicating if the game is currently running
  bool game_running_;
};

#endif  // INCLUDE_RULES_H_