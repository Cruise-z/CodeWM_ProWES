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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings for game logic.
 */
Rules::Rules() : game_over_(false) {
}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Evaluates whether the snake has collided with the game map boundaries
 * or with its own body segments.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map that defines boundaries.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head_position = snake.GetHeadPosition();
  
  // Check if the head is outside the map boundaries
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if the head collides with any body segment
  std::vector<Snake::Position> body_positions = snake.GetBodyPositions();
  
  // Skip the head when checking for collisions with body segments
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (body_positions[i] == head_position) {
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
  // Check if food is already consumed
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the snake's head position and food position
  Snake::Position head_position = snake.GetHeadPosition();
  Food::Position food_position = food.GetPosition();
  
  // Check if they match
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to transition the game to its next state. This includes
 * handling food consumption, snake growth, and game over conditions.
 * 
 * @param snake The snake entity whose state needs updating.
 * @param food The food item that may be consumed.
 * @param map The game map for boundary checking.
 * @param game_over Reference to a boolean flag indicating game over state.
 * @return true if the game state was updated successfully, false otherwise.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over = true;
    return true;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    food.Consume();
    
    // Note: Food regeneration is handled by the Game class
    // This is intentional to keep game logic separated from map rendering
  }
  
  return true;
}