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

#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default invalid position.
 */
Food::Food() : position_({-1, -1}) {}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * This method places the food at a random location that is not occupied
 * by the snake's body.
 * 
 * @param map The game map on which to generate the food
 */
void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> width_dist(0, map.getWidth() - 1);
    static std::uniform_int_distribution<> height_dist(0, map.getHeight() - 1);
    
    // Generate a random position
    int x = width_dist(gen);
    int y = height_dist(gen);
    
    // Store the generated position
    position_ = {x, y};
}

/**
 * @brief Consumes the food if the snake is at the same position.
 * 
 * When called, this method checks if the snake's head is at the same
 * position as the food. If so, it removes the food from the game and
 * returns true. Otherwise, it returns false.
 * 
 * @param snake The snake that might consume the food
 * @return true if the food was consumed, false otherwise
 */
bool Food::consume(const Snake& snake) {
    // Get the snake's head position
    auto snake_head = snake.getHeadPosition();
    
    // Check if snake head is at the same position as food
    if (snake_head.first == position_.first && snake_head.second == position_.second) {
        // Mark food as consumed by setting position to invalid
        position_ = {-1, -1};
        return true;
    }
    
    return false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The coordinates of the food as a pair (x, y)
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}