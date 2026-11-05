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
Rules::Rules() : game_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid (out of bounds or collides
 * with its own body). This method should be called each frame to check for
 * game-over conditions.
 * 
 * @param snake Reference to the snake whose head position is checked
 * @param map Reference to the game map to validate positions
 * @return bool True if collision detected, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Check if head position is within map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto body = snake.GetBody(); // This method needs to be added to Snake class
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i][0] == head[0] && body[i][1] == head[1]) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is at the same position as the food.
 * This method should be called each frame to detect food consumption.
 * 
 * @param snake Reference to the snake whose head position is checked
 * @param food Reference to the food item to compare positions with
 * @return bool True if food is consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is available, no consumption can occur
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get positions
  auto snake_head = snake.GetHeadPosition();
  auto food_pos = food.GetPosition();
  
  // Check if positions match
  return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the transition between different game states.
 * It should be called after checking for collisions and food consumption
 * to update the game accordingly (e.g., grow the snake, generate new food,
 * or end the game).
 * 
 * @param snake Reference to the snake to potentially grow
 * @param food Reference to the food to potentially consume and regenerate
 * @param map Reference to the map (used for validation if needed)
 * @return bool True if game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map, snake);
  }
  
  return game_running_;
}