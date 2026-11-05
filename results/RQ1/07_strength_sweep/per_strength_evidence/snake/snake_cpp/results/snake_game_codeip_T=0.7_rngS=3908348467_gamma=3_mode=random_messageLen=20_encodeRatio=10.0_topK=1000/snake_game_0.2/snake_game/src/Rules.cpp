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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head = snake.getHeadPosition();
  
  // Check if head collides with map boundaries
  if (!map_.isValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  // (excluding the head itself)
  std::vector<Position> snake_positions = snake.getPositions();
  // Remove the head position since we don't want to check collision with itself
  if (!snake_positions.empty()) {
    snake_positions.erase(snake_positions.begin());
  }
  
  // Check if head position matches any body position
  return std::find(snake_positions.begin(), snake_positions.end(), head) 
         != snake_positions.end();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.getHeadPosition() == food.getPosition();
}

bool Rules::updateGameState(Snake& snake, Food& food) const {
  // Check if food was consumed
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    // Generate new food
    food.generate(map_);
  }
  
  // Game continues if no collision occurred
  return !checkCollision(snake);
}