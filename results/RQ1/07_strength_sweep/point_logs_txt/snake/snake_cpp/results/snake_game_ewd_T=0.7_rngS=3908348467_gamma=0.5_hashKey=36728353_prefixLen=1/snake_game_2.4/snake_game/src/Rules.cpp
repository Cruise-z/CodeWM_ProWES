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
 * Initializes the rules engine with a reference to the game map.
 * 
 * @param map The game map to apply rules to
 */
Rules::Rules(const Map& map)
    : map_(map) {
}

/**
 * @brief Checks for collisions between snake and game boundaries/map.
 * 
 * Determines if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake to check for collisions
 * @return true if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  const auto head_position = snake.getPosition();
  
  // Check if head is outside map boundaries
  if (!map_.isValidPosition(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto body_positions = snake.getPositions();
  // Skip the first element (head) when checking for collisions with body
  auto body_segments_begin = body_positions.begin() + 1;
  auto body_segments_end = body_positions.end();
  
  // Look for any body segment that matches the head position
  return std::find(body_segments_begin, body_segments_end, head_position) 
         != body_segments_end;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check
 * @param food The food item to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is not already consumed
  if (food.isConsumed()) {
    return false;
  }
  
  // Check if snake head position matches food position
  return snake.getPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game logic such as growing the snake when food is consumed
 * and generating new food.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food item whose state needs updating
 */
void Rules::updateGameState(Snake* snake, Food* food) {
  // Check if food was consumed
  if (checkFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->grow();
    
    // Consume the food
    food->consume();
  }
}