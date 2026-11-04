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

// Forward declarations to avoid circular dependencies
class Snake;
class Food;
class Map;

/**
 * @brief Implements the game rules and state transitions.
 * 
 * This class contains all the logic for checking collisions, 
 * detecting food consumption, and updating the game state.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake entity to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake entity to check for food consumption.
   * @param food The food entity to check against.
   * @return true if food was consumed, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake
   * when food is consumed and setting the game over flag when collisions occur.
   * 
   * @param snake The snake entity to update.
   * @param food The food entity to update.
   * @param map The game map to check against.
   * @param game_over Reference to the game over flag to update.
   * @return true if the game state was updated successfully, false otherwise.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // No private members required for this implementation
};

#endif  // INCLUDE_RULES_H_