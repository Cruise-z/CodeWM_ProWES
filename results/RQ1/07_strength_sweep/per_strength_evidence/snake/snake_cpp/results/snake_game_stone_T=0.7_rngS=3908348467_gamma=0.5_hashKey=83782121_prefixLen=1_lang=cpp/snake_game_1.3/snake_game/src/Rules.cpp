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
 * Initializes the rules engine with default settings. The rules engine
 * doesn't store state itself but uses the state of other components
 * to determine game outcomes.
 */
Rules::Rules()
    : is_game_running_(true) {
}

/**
 * @brief Checks if the snake has collided with the game boundaries or itself.
 * 
 * Determines whether the snake's head position is outside the map boundaries
 * or has intersected with any part of its own body.
 * 
 * @param snake The current state of the snake
 * @param map The game map boundaries
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside map boundaries
  auto head_position = snake.GetHeadPosition();
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check if snake has collided with itself
  return snake.IsSelfCollision();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The current state of the snake
 * @param food The current state of the food
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  auto snake_head = snake.GetHeadPosition();
  auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the appropriate game state changes such as growing the snake
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake whose state may be modified
 * @param food Reference to the food whose state may be modified
 * @param map The game map (used for boundary checks)
 * @return true if the game should continue, false if the game is over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(snake, map)) {
    is_game_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake when food is consumed
    snake.Grow();
    // Consume the current food
    food.Consume();
    // Generate new food
    food.Generate();
  }
  
  return is_game_running_;
}