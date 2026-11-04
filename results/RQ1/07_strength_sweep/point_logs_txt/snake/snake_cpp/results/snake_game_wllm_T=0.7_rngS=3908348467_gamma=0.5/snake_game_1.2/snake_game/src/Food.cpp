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
    : position_(position), is_available_(true) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method places food at a new random location on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param snake Reference to the snake to avoid overlapping positions
 * @param map Reference to the game map for boundary checks
 */
void Food::Generate(const Snake& snake, const Map& map) {
    if (is_available_) {
        // If food is still available, don't regenerate
        return;
    }
    
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that's valid
    while (!valid_position) {
        new_position = Position(x_dist(gen), y_dist(gen));
        
        // Check if the position is valid (within map boundaries)
        if (!map.IsValidPosition(new_position)) {
            continue;
        }
        
        // Check if the position overlaps with any snake segment
        bool overlaps_with_snake = false;
        for (const auto& segment : snake.segments_) {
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
    
    position_ = new_position;
    is_available_ = true;
}

/**
 * @brief Consumes the food if it exists.
 * 
 * Marks the food as consumed and returns true if consumption was successful.
 * Once consumed, the food must be regenerated before it can be consumed again.
 * 
 * @return True if food was successfully consumed, false if already consumed
 */
bool Food::Consume() {
    if (is_available_) {
        is_available_ = false;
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
 * @brief Checks if the food is currently available for consumption.
 * 
 * @return True if food is available, false if already consumed
 */
bool Food::IsAvailable() const {
    return is_available_;
}