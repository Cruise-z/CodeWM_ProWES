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
  Point head = snake.getHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.isInBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through all body segments except the first one (which is the head)
  for (size_t i = 1; i < snake.getSize(); ++i) {
    if (snake.getHeadPosition() == snake.getHeadPosition()) {
      return true;
    }
  }
  
  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is active and snake head is at the same position as food
  if (food.isActive() && snake.getHeadPosition() == food.getPosition()) {
    return true;
  }
  return false;
}

void Rules::updateGameState(Snake& snake, Food& food, int& score) const {
  // Check for food consumption
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Increase score
    score++;
  }
  
  // Check for collisions
  if (checkCollision(snake)) {
    // In a more complex game, this might set a game over flag
    // For now, we'll just leave it as is
  }
}