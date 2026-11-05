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

/**
 * @brief Defines the game rules and state transition logic.
 * 
 * The Rules class encapsulates all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state updates.
 * It ensures that the game follows consistent rules and transitions between states.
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
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Determines whether the snake has collided with the map boundaries
   * or with its own body. Returns true if a collision is detected.
   * 
   * @return true if collision occurred, false otherwise.
   */
  bool CheckCollision();

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * Returns true if food has been consumed.
   * 
   * @return true if food was consumed, false otherwise.
   */
  bool CheckFoodConsumption();

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the game rules to update the overall game state.
   * It might handle things like scoring, level progression, or game over conditions.
   */
  void UpdateGameState();

 private:
  // Rules properties
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_