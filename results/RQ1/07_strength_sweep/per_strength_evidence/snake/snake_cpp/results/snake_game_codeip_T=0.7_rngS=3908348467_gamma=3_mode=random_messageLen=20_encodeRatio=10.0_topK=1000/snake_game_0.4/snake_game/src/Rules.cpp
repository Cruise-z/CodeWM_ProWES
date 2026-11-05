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

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.getHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.isWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  auto positions = snake.getPositions();
  // Remove the head from positions to avoid self-collision check
  positions.erase(positions.begin());
  
  // Check if head position matches any body segment
  return std::find(positions.begin(), positions.end(), head) != positions.end();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head = snake.getHeadPosition();
  
  // Get the food position
  auto food_pos = food.getPosition();
  
  // Check if head position matches food position
  return head == food_pos;
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check for collisions
  if (checkCollision(snake, map)) {
    return false;  // Game over on collision
  }
  
  // Check for food consumption
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food (generates new food)
    food.consume(map.getWidth(), map.getHeight());
  }
  
  // If no collision and no game over condition, continue playing
  return true;
}