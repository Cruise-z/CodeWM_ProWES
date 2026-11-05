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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to collision
 * with its own body or the game map boundaries.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is within map bounds
  if (!map.IsWithinBounds(snake.GetHead())) {
    return true;
  }
  
  // Check if snake head collides with any body segment (excluding head itself)
  const auto& body = snake.GetBody();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == snake.GetHead()) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check.
 * @param food The food item to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }
  
  return snake.GetHead() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake when
 * food is consumed, or ending the game when a collision occurs.
 * 
 * @param snake The snake entity to update.
 * @param food The food item to update.
 * @param map The game map to check.
 * @return true if the game should continue, false if the game is over.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check for collisions first
  if (CheckCollision(snake, map)) {
    game_over_ = true;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
  }
  
  return true;
}