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
 * @param map The game map used for boundary checks and position validation
 */
Rules::Rules(const Map& map) : map_(map) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid due to self-collision
 * or going out of map bounds.
 * 
 * @param snake The snake to check for collisions
 * @return true if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head = snake.getHeadPosition();
  
  // Check if head is out of map boundaries
  if (!map_.isValidPosition(head)) {
    return true;
  }
  
  // Check for self-collision by seeing if head position matches any body segment
  auto positions = snake.getPositions();
  // Skip the head (first element) when checking for self-collision
  positions.erase(positions.begin());
  
  return std::find(positions.begin(), positions.end(), head) != positions.end();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption
 * @param food The food item to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is not already consumed
  if (food.isConsumed()) {
    return false;
  }
  
  // Compare snake head position with food position
  return snake.getHeadPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game logic such as growing the snake when food is consumed
 * and generating new food after consumption.
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map used for validation
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map);
  }
}