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
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to collision
 * with its own body or the map edges.
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  Snake::Body body = snake.GetBody();
  for (size_t i = 0; i < body.size(); ++i) {
    if (body[i] == head && i > 0) {  // Skip head comparison with itself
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
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food hasn't been consumed yet
  if (food.IsConsumed()) {
    return false;
  }
  
  // Compare head position with food position
  return snake.GetHeadPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for growing the snake when food is eaten
 * and marking food as consumed. It should be called after checking for
 * food consumption.
 * 
 * @param snake Reference to the snake object to potentially grow
 * @param food Reference to the food object to consume
 */
void Rules::UpdateGameState(Snake& snake, Food& food) const {
  // If food was consumed, grow the snake and mark food as consumed
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
  }
}