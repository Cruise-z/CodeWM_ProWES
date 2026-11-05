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
#include <set>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules manager with a reference to the game map.
 * 
 * @param map The game map on which the rules will be applied.
 */
Rules::Rules(const Map& map)
    : map_(map) {
}

/**
 * @brief Checks if the snake has collided with anything.
 * 
 * Determines if the snake's head has collided with the map boundaries
 * or with any part of its own body.
 * 
 * @param snake The snake to check for collisions.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head = snake.get_head();
  
  // Check if the head is outside the map boundaries
  if (!map_.is_valid_position(head)) {
    return true;
  }
  
  // Check if the head collides with any body segment
  std::vector<Position> body = snake.get_body();
  
  // Skip the head (first element) when checking for collisions with body
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food item to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.get_head();
  Position food_pos = food.get_position();
  
  return head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game logic such as growing the snake when food is consumed
 * and generating new food after consumption.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food item whose state needs to be updated.
 */
void Rules::UpdateGameState(Snake& snake, Food& food) const {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
  }
}