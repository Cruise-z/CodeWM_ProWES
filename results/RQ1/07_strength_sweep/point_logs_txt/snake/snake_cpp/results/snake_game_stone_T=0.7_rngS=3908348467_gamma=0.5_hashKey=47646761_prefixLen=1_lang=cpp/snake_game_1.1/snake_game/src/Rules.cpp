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
 */
Rules::Rules() = default;

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is within map bounds
  if (!map.IsWithinBounds(snake.GetHead())) {
    return true;
  }
  
  // Check for self collision
  return CheckSelfCollision(snake);
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return True if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  return snake.GetHead() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method should be called after each game tick to update the game state
 * according to the rules (e.g., grow snake, generate new food, etc.).
 * 
 * @param snake The snake whose state needs updating.
 * @param food The food whose state needs updating.
 * @param map The game map.
 * @return True if the game should continue, false if game over.
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate(map);
  }
  
  return true;
}

/**
 * @brief Helper method to check if snake head collides with any body segment
 * 
 * @param snake The snake to check for self collision
 * @return True if self collision occurred, false otherwise
 */
bool Rules::CheckSelfCollision(const Snake& snake) const {
  const auto& head = snake.GetHead();
  const auto& body = snake.GetBody();
  
  // Skip the head (first element) when checking for collisions
  // Start from the second element (index 1) to avoid comparing head with itself
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}