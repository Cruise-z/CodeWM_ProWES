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
 * Initializes the food with a default position.
 */
Food::Food()
    : position_({kDefaultX, kDefaultY}),
      consumed_(false) {
}

/**
 * @brief Generates new food at a random position.
 * 
 * Places the food at a new location within the game map boundaries.
 * The position is chosen randomly, avoiding occupied positions.
 */
void Food::Generate() {
    // In a real implementation, this would use a proper random number generator
    // and avoid positions occupied by the snake
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
    static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
    
    position_[0] = dis_x(gen);
    position_[1] = dis_y(gen);
    
    // Mark as not consumed
    consumed_ = false;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed and prepares it for removal from the game.
 * This method is typically called when the snake eats the food.
 */
void Food::Consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::vector<int> The x,y coordinates of the food.
 */
std::vector<int> Food::GetPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position The new position as a vector of x,y coordinates.
 */
void Food::SetPosition(const std::vector<int>& position) {
    position_ = position;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
    return consumed_;
}