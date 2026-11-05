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
Rules::Rules() : game_running_(true) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with
 * its own body, which would result in game over.
 * 
 * @param snake Reference to the snake object to check
 * @param map Reference to the game map to check boundaries
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_pos = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto body = snake.GetBody();
  // Skip the first element (head) when checking for collisions
  auto body_segments = body.begin() + 1;
  
  // Iterate through body segments to check for collision
  for (auto it = body_segments; it != body.end(); ++it) {
    if (head_pos == *it) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position,
 * indicating that food has been consumed.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food is active
  if (!food.IsActive()) {
    return false;
  }
  
  // Get positions
  auto snake_head = snake.GetHeadPosition();
  auto food_pos = food.GetPosition();
  
  // Return true if positions match
  return snake_head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as growing the snake
 * when food is consumed, or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake object to potentially grow
 * @param food Reference to the food object to possibly consume
 * @param map Reference to the game map for boundary checks
 * @return true if the game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(snake, map)) {
    game_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
  }
  
  return game_running_;
}