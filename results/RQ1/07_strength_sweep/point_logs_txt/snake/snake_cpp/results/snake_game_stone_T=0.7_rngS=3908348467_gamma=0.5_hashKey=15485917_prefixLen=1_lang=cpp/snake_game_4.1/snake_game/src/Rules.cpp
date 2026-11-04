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
 * Initializes the rules engine with default parameters.
 */
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake object to check for collisions.
 * @param map The map object to check against boundaries.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head_pos = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }
  
  // Check if head collides with any body segment
  std::vector<Snake::Position> body = snake.GetBody();
  // Skip the head (index 0) since we're checking if head collides with body
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_pos) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake object to check for food consumption.
 * @param food The food object to check against.
 * @return true if the snake's head position matches the food position, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Snake::Position head_pos = snake.GetHeadPosition();
  Food::Position food_pos = food.GetPosition();
  
  return head_pos == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method orchestrates the application of game rules, including:
 * - Handling food consumption (growing the snake)
 * - Generating new food when consumed
 * - Checking for game-over conditions
 * 
 * @param snake The snake object to update.
 * @param food The food object to update.
 * @param map The map object to validate against.
 * @return true if the game should continue, false if game-over condition is met.
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }
  
  // Move the snake
  snake->Move();
  
  return is_running_;
}