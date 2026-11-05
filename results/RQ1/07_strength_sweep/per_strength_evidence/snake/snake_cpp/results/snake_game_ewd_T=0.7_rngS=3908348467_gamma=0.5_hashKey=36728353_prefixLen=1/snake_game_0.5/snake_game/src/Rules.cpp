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

bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head = snake.getHeadPosition();
  
  // Check if head collides with map boundaries
  if (!map_.isValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through all segments except the first (which is the head)
  for (size_t i = 1; i < snake.getLength(); ++i) {
    if (snake.getHeadPosition() == snake.getPositionAt(i)) {
      return true;
    }
  }
  
  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is active and snake's head is at the same position as food
  if (!food.isActive()) {
    return false;
  }
  
  return snake.getHeadPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food) const {
  // Check if food is consumed
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food at a different location
    food.generate(map_);
  }
}