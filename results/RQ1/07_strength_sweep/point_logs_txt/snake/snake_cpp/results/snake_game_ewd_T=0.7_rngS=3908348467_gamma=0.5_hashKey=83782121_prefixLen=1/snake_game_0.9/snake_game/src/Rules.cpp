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
Rules::Rules() {
  // No initialization required for current implementation
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid, which could be due to
 * colliding with the map boundary or with the snake's own body.
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision detected, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  // We skip the first element (head) since we're comparing head with body
  const std::vector<Snake::Position>& body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is at the same position as the food.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food is consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return snake.GetPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as growing the snake when
 * food is consumed or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake object to potentially grow
 * @param food Reference to the food object to potentially consume
 * @param map Reference to the game map for validation
 * @param is_game_over Reference to boolean flag indicating game over state
 * @return true if game state was updated, false otherwise
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& is_game_over) const {
  bool state_changed = false;
  
  // Check for collision
  if (CheckCollision(snake, map)) {
    is_game_over = true;
    state_changed = true;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
    
    state_changed = true;
  }
  
  return state_changed;
}