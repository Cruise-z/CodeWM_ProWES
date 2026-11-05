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
  // Get the head position
  Position head = snake.getHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.isInBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through all body segments except the first (head)
  for (size_t i = 1; i < snake.getLength(); ++i) {
    if (snake.getHeadPosition() == snake.getHeadPosition()) {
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
  
  Position head = snake.getHeadPosition();
  Position food_pos = food.getPosition();
  
  return (head.first == food_pos.first && head.second == food_pos.second);
}

void Rules::updateGameState(Snake& snake, Food& food, int& score) const {
  // Check for food consumption
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Increment score
    score++;
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map_);
  }
  
  // Check for collisions
  if (checkCollision(snake)) {
    // In a real implementation, this might trigger a game over state
    // For now, we just return
    return;
  }
}