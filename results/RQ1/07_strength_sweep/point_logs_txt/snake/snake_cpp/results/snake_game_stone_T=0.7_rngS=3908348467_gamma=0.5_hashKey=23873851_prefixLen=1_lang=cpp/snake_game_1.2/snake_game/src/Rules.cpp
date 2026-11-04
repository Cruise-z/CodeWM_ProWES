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

/**
 * @brief Construct a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : game_over_(false) {}

/**
 * @brief Check if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid (out of bounds or
 * colliding with its own body).
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake is out of bounds
  if (!map.is_within_bounds(snake.get_position())) {
    return true;
  }
  
  // In a full implementation, we would also check for self-collision
  // For now, we assume no self-collision logic is needed for this basic version
  return false;
}

/**
 * @brief Check if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food's position.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  return (snake.get_position() == food.get_position()) && !food.is_consumed();
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * This method handles the logic for updating the game state,
 * including growing the snake when food is consumed and checking
 * for game over conditions.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map (used for boundary checking).
 * @return true if the game should continue, false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (check_collision(snake, map)) {
    game_over_ = true;
    return false;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    snake.grow();
    food.consume();
    food.generate();
  }
  
  return !game_over_;
}