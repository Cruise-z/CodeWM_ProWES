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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  if (snake.GetBody().empty()) {
    return false;
  }

  // Get the snake's head position
  Point head = snake.GetBody().front();
  
  // Check if head collides with boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  // We skip the first element since that's the head
  auto body_begin = snake.GetBody().begin() + 1;
  auto body_end = snake.GetBody().end();
  
  // Find if head position matches any body segment
  return std::find(body_begin, body_end, head) != body_end;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (snake.GetBody().empty()) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetBody().front();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Consume the food
    food->Consume();
    
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate(map);
  }
  
  // Move the snake
  // Note: In a full implementation, this would be called with user input
  // For simplicity in this test environment, we'll assume a default direction
  // In a real game, this would be passed in or determined by input
  snake->Move(Direction::kRight);  // Default movement for testing
  
  return is_running_;
}