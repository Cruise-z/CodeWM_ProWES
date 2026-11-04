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
 * @param map The game map to enforce boundaries on.
 */
Rules::Rules(const Map& map)
    : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake) const {
  // Check if snake head is within map boundaries
  const auto head_position = snake.GetHeadPosition();
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }

  // Check if snake head collides with any body segment
  const auto snake_positions = snake.GetPositions();
  // Skip the head position (index 0) since we're checking for collision with body
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head_position) {
      return true;
    }
  }

  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return bool True if the snake head is at the same position as the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAlive()) {
    return false;
  }
  
  const auto head_position = snake.GetHeadPosition();
  const auto food_position = food.GetPosition();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the core game logic updates such as:
 * - Snake growth when food is consumed
 * - Food regeneration when consumed
 * - Game over condition checking
 * 
 * @param snake The snake whose state needs updating.
 * @param food The food whose state needs updating.
 * @param should_grow Reference to a boolean indicating if the snake should grow.
 * @param should_end Reference to a boolean indicating if the game should end.
 */
void Rules::UpdateGameState(Snake* snake, Food* food, bool* should_grow, bool* should_end) const {
  // Handle snake growth
  if (*should_grow) {
    snake->Grow();
    *should_grow = false;
  }
  
  // Handle food consumption and regeneration
  if (CheckFoodConsumption(*snake, *food)) {
    food->Consume();
    
    // Generate new food at a random position (simplified for this implementation)
    // In a real game, this would use proper randomization
    const auto new_position = std::make_pair(15, 15);  // Simplified position
    food->Generate(new_position);
  }
  
  // Check for game over condition
  if (CheckCollision(*snake)) {
    *should_end = true;
  }
}