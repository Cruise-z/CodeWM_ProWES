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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules()
    : game_over_(false) {
}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  if (!map.is_within_bounds(snake.get_head_position())) {
    return true;
  }
  
  // Check if snake head collides with any part of its body
  auto head = snake.get_head_position();
  auto positions = snake.get_positions();
  
  // Skip the head when checking for self-collision
  auto body_positions = std::vector<std::pair<int, int>>(positions.begin() + 1, positions.end());
  
  return std::find(body_positions.begin(), body_positions.end(), head) != body_positions.end();
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.get_head_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // In this simple implementation, we don't need to do anything special here
  // The game state is managed in the Game class through the main loop
  // This function exists to allow for future expansion of game rules
}