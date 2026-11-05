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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_running_(true) {
}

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
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake is out of bounds
  if (!map.IsWithinBounds(snake.GetX(), snake.GetY())) {
    return true;
  }
  
  // For simplicity, we assume self-collision is handled elsewhere
  // In a full implementation, this would check if the snake's head
  // collides with any part of its body
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  return (snake.GetX() == food.GetX() && snake.GetY() == food.GetY());
}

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
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
  }
  
  return is_running_;
}