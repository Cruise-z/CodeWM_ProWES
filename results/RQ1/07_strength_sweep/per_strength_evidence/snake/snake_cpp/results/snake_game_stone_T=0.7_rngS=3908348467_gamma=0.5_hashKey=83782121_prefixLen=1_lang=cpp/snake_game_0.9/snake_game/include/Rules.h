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

class Snake;
class Food;
class Map;

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, such as collision detection, food consumption,
 * and game over conditions. It acts as the decision maker for the game.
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
   * Determines whether the snake's current position violates game rules
   * by checking against map boundaries and self-collision.
   * 
   * @param snake The snake entity to check
   * @param map The game map to check against
   * @return bool True if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check
   * @param food The food item to check against
   * @return bool True if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to transition the game to its next state.
   * This might involve growing the snake, generating new food, or ending the game.
   * 
   * @param snake The snake entity to update
   * @param food The food item to update
   * @param map The game map to consider
   * @return bool True if the game should continue, false if game over
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// Flag indicating if the game is currently in a running state
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_