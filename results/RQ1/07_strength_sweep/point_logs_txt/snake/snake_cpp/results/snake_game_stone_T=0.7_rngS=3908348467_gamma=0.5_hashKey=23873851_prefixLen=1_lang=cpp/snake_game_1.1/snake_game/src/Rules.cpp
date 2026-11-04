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

#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the game should end based on collision rules.
 * A collision occurs if the snake's head hits its own body or goes out
 * of the map boundaries.
 * 
 * @param snake The snake instance to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get snake head position
  auto head_position = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with body
  auto body = snake.GetBody();
  for (const auto& segment : body) {
    if (segment == head_position) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head is currently at the same position
 * as the food.
 * 
 * @param snake The snake instance to check.
 * @param food The food instance to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return snake.GetPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies all necessary state changes, such as making the
 * snake grow when food is consumed, or ending the game if a collision
 * occurs.
 * 
 * @param snake The snake instance to update.
 * @param food The food instance to update.
 * @param map The game map (used for boundary checks).
 * @param game_over Reference to the game over flag to update.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
  // Check for collisions first
  if (CheckCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Generate new food at a valid position
    food.Generate(snake.GetPosition(), snake.GetBody());
  }
}