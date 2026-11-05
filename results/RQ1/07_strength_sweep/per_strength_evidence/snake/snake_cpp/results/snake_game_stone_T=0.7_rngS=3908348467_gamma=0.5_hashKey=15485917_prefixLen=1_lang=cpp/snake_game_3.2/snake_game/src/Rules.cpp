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
 * @param map The game map to enforce boundaries on
 */
Rules::Rules(const Map& map)
    : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake) const {
  // Check if snake head is within map bounds
  const auto head_position = snake.GetHeadPosition();
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }

  // Check if snake head collides with any body segment
  const auto body_positions = snake.GetBodyPositions();
  // Skip the head (index 0) since we're checking if head collides with body
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (body_positions[i] == head_position) {
      return true;
    }
  }

  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return true if the snake's head is at the same position as the food, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }

  const auto head_position = snake.GetHeadPosition();
  const auto food_position = food.GetPosition();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles game logic such as growing the snake when food is eaten
 * and regenerating food after consumption.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param new_food_position The new position for food regeneration
 */
void Rules::UpdateGameState(Snake* snake, Food* food, const Position& new_food_position) {
  if (snake == nullptr || food == nullptr) {
    return;
  }

  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the current food
    food->Consume();
    
    // Generate new food at the specified position
    food->Generate(new_food_position);
  }
}