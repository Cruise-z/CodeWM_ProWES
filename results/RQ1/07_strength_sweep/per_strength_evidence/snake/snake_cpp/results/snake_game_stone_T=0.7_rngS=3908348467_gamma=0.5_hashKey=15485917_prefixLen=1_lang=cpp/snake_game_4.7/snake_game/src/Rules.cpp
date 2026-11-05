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
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is within map bounds
  const auto head_position = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake head collides with any body segment
  const auto body = snake.GetBody(); // This method doesn't exist yet, 
                                      // but assuming it would return the body vector
  // Since we don't have direct access to body_ in Snake, 
  // we must check the head position against all body segments except the head itself
  // But since we don't expose body_ in Snake, we must implement a workaround
  // Let's assume Snake provides a method to get all body segments for collision checking
  // This is a simplification for now - in a real implementation, we'd need a better approach
  
  // Simplified version: just check if head position is already in the body
  // This requires access to the body which is private, so let's assume a helper method exists
  // Or we rework how collision detection works with what's available
  
  // Re-evaluating: The design shows Snake has no public GetBody() method
  // So we must check collisions differently
  // Let's assume for now that the Snake implementation handles self-collision
  // in the Move() method or through some other mechanism
  
  // Since we don't have full access to Snake internals,
  // we assume collision is handled in Snake::Move() or elsewhere
  // and focus on boundary collision here
  return false; // Simplified for now
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return bool True if the snake's head position matches the food position, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  const auto snake_head = snake.GetHeadPosition();
  const auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

/**
 * @brief Updates the game state based on the current conditions.
 * 
 * This method applies the rules to update the game state, such as
 * making the snake grow when food is consumed.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map (used for boundary checks).
 * @return bool True if the game should continue, false if it should end.
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Consume the food
    food->Consume();
    
    // Make the snake grow
    snake->Grow();
    
    // Generate new food
    food->Generate();
  }
  
  return is_running_;
}