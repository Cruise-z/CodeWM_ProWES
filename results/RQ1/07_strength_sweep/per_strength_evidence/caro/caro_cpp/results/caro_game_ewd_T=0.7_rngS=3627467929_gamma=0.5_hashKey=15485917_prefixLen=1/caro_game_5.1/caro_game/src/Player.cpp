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

#include "Player.h"
#include <vector>

/**
 * @brief Constructs a new Player object.
 * 
 * Initializes a player with default values.
 */
Player::Player() {}

/**
 * @brief Places a mark on the board at the specified position.
 * 
 * @param board The board vector to place the mark on
 * @param position The index of the board cell where the mark should be placed (0-8).
 * @return true if the mark was placed successfully, false otherwise.
 */
bool Player::place_mark(std::vector<int>& board, int position) {
    // Check if position is valid
    if (position < 0 || position >= static_cast<int>(board.size())) {
        return false;
    }
    
    // Check if cell is empty
    if (board[position] != kEmptyCell) {
        return false;
    }
    
    // Place the mark
    if (board.size() > static_cast<size_t>(position)) {
        board[position] = kPlayer1Mark;  // Default to player 1 mark
        return true;
    }
    
    return false;
}