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
 * Initializes the rules engine with references to game components
 * needed for rule enforcement.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food item
 * @param map Reference to the game map
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake),
      food_(food),
      map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or boundaries.
 * 
 * Evaluates the current snake position against game boundaries and
 * self-collision conditions to determine if the game should end.
 * 
 * @return true if collision detected, false otherwise
 */
bool Rules::CheckCollision() const {
  // Check if snake head is out of map bounds
  auto head_position = snake_.GetHeadPosition();
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake has collided with itself
  if (snake_.HasCollidedWithSelf()) {
    return true;
  }
  
  // No collision detected
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position,
 * indicating food consumption.
 * 
 * @return true if food consumed, false otherwise
 */
bool Rules::CheckFoodConsumption() const {
  // Check if food is active and snake head is at food position
  if (food_.IsActive()) {
    auto snake_head = snake_.GetHeadPosition();
    auto food_position = food_.GetPosition();
    return snake_head == food_position;
  }
  
  return false;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to modify game state such as growing the snake
 * when food is consumed or ending the game when collisions occur.
 * 
 * @return true if game should continue, false if game over
 */
bool Rules::UpdateGameState() {
  // Check for food consumption
  if (CheckFoodConsumption()) {
    // Consume the food
    food_.Consume();
    
    // Grow the snake
    snake_.Grow();
  }
  
  // Check for collisions
  if (CheckCollision()) {
    return false;  // Game over
  }
  
  // Game continues
  return true;
}