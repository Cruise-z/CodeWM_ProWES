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

bool Rules::CheckCollision(const Snake& snake) const {
  // Check if snake has collided with boundaries
  const auto& body = snake.GetBody();
  if (body.empty()) {
    return false;
  }
  
  Point head = body.front();
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake has collided with itself
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsEaten()) {
    return false;
  }
  
  const auto& body = snake.GetBody();
  if (body.empty()) {
    return false;
  }
  
  Point head = body.front();
  Point food_pos = food.GetPosition();
  
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake* snake, Food* food) const {
  // Check for collisions
  if (CheckCollision(*snake)) {
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Consume();
  }
  
  return true;
}