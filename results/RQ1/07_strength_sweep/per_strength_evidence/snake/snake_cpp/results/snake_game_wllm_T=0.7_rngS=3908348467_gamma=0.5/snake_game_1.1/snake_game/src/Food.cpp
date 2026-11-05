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
 * @param position Initial position of the food
 */
Food::Food(const Position& position)
    : position_(position),
      is_active_(true) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method generates food at a new random position on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param snake Reference to the snake to avoid overlapping with it
 * @param map Reference to the game map to ensure valid positions
 */
void Food::Generate(const Snake& snake, const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distribution for valid positions
    std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that's not occupied by the snake
    while (!valid_position) {
        new_position = Position(x_dist(gen), y_dist(gen));
        
        // Check if the new position is valid (within map boundaries)
        if (map.IsValidPosition(new_position)) {
            // Check if the new position doesn't overlap with the snake
            bool overlaps_with_snake = false;
            for (const auto& segment : snake.GetBodyPositions()) {
                if (segment.x == new_position.x && segment.y == new_position.y) {
                    overlaps_with_snake = true;
                    break;
                }
            }
            
            // If no overlap, this is a valid position
            if (!overlaps_with_snake) {
                valid_position = true;
            }
        }
    }
    
    // Set the new position and activate the food
    position_ = new_position;
    is_active_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed and returns whether it was successfully consumed.
 * Once consumed, the food needs to be regenerated.
 * 
 * @return True if the food was successfully consumed, false if already consumed
 */
bool Food::Consume() {
    if (is_active_) {
        is_active_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position of the food
 */
Position Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return True if the food is active, false if it has been consumed
 */
bool Food::IsActive() const {
    return is_active_;
}