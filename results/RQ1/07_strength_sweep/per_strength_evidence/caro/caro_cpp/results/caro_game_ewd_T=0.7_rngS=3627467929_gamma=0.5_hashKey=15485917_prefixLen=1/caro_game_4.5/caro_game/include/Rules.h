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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include <vector>

/**
 * @brief Implements the rules of the Tic Tac Toe game.
 * 
 * This class provides functionality to validate moves and determine if a player has won.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if there is a winner on the board.
     * 
     * Evaluates the current board state to determine if any player has won
     * by getting three of their marks in a row (horizontally, vertically, or diagonally).
     * 
     * @param board The current state of the game board (size 9), where:
     *              0 = empty cell, 1 = player 1's mark, 2 = player 2's mark
     * @return bool True if a player has won, false otherwise
     */
    bool check_win(const std::vector<int>& board) const;

 private:
    static const int kBoardSize = 9;     /**< Size of the Tic Tac Toe board */
    static const int kWinningLineLength = 3; /**< Number of cells in a winning line */
};

#endif  // INCLUDE_RULES_H_