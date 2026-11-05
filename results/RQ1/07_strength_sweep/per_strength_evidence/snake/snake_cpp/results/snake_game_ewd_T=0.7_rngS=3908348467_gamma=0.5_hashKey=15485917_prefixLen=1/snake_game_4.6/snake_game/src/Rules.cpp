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
#include <stdexcept>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : game_over_(false) {}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * @param snake The snake to check for boundary collision
 * @param map The game map to check against
 * @return true if collision with map boundaries occurred, false otherwise
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const auto& body = snake.getBody();
    Point head = body.front();
    
    // Check if head position is within map boundaries
    return !map.isInBounds(head);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake The snake to check for self-collision
 * @return true if collision with self occurred, false otherwise
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return true if snake head is at the same position as food, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // If food is not valid, it cannot be consumed
    if (!food.isValid()) {
        return false;
    }
    
    // Get the snake's head position
    const auto& body = snake.getBody();
    Point head = body.front();
    
    // Check if head position matches food position
    return head == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method determines whether the game should continue or end
 * based on collision detection and other game rules.
 * 
 * @param snake The snake in the game
 * @param food The food in the game
 * @param map The game map
 * @return true if game should continue, false if game over
 */
bool Rules::update_game_state(const Snake& snake, const Food& food, const Map& map) {
    // Check for boundary collision
    if (check_boundary_collision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check for self collision
    if (check_self_collision(snake)) {
        game_over_ = true;
        return false;
    }
    
    // Game continues if no collisions occurred
    return true;
}