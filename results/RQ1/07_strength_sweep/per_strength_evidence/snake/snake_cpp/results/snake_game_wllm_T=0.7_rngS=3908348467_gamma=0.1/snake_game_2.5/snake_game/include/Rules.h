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
 * @brief Defines the game rules and state transitions.
 * 
 * The Rules class encapsulates all the business logic for the game,
 * including collision detection, food consumption checks, and game state updates.
 * It ensures the game follows consistent rules and maintains proper state transitions.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * self-collision or going out of map bounds.
   * 
   * @param snake The snake object to check for collisions.
   * @param map The game map to check boundaries against.
   * @return True if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * This method determines if the snake's head position matches the food position.
   * 
   * @param snake The snake object to check for food consumption.
   * @param food The food object to check against.
   * @return True if food was consumed, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for updating the game state after each move,
   * including growing the snake when food is consumed and generating new food.
   * 
   * @param snake The snake object to update.
   * @param food The food object to update.
   * @param map The game map to use for boundary checks.
   */
  void update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  // Flag indicating if the game is currently running
  bool is_running_;
  
  // Default game state
  static constexpr bool kDefaultIsRunning = true;
};

#endif  // INCLUDE_RULES_H_