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
 * This class provides functionality to validate moves and check for win conditions
 * based on standard Tic Tac Toe rules.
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
     * @brief Checks if the specified player has won the game.
     * 
     * Evaluates the current board state to determine if the given player has
     * achieved a winning condition (three in a row, column, or diagonal).
     * 
     * @param board The current state of the game board (size 9, values 0=empty, 1=player1, 2=player2)
     * @param player The player number (1 or 2) to check for a win
     * @return true if the specified player has won, false otherwise
     */
    bool check_win(const std::vector<int>& board, int player) const;

 private:
    static const int kEmptyCell = 0;     ///< Represents an empty cell on the board
    static const int kPlayer1Mark = 1;   ///< Mark representing player 1
    static const int kPlayer2Mark = 2;   ///< Mark representing player 2
    static const int kBoardSize = 9;     ///< Total number of cells in the board
    static const int kWinningLineLength = 3; ///< Number of cells in a winning line

    /**
     * @brief Checks if a specific line (row, column, or diagonal) contains a win for the player.
     * 
     * @param board The current state of the game board
     * @param line_indices Indices of cells that form the line to check
     * @param player The player number to check for a win
     * @return true if the player has won on this line, false otherwise
     */
    bool IsWinningLine(const std::vector<int>& board, 
                       const std::vector<int>& line_indices, 
                       int player) const;
};

#endif  // INCLUDE_RULES_H_