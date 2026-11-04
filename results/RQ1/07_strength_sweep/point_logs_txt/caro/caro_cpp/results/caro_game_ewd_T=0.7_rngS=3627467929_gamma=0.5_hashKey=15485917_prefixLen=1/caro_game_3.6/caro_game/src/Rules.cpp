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
#include <vector>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
    // Initialize an empty 3x3 board represented as a vector of vectors
    board_.resize(3, std::vector<char>(3, ' '));
}

/**
 * @brief Checks if there is a winner in the current game state.
 * 
 * This method evaluates the current board state to determine if
 * a player has won the game by getting three of their marks in a row
 * horizontally, vertically, or diagonally.
 * 
 * @return bool True if a win condition is met, false otherwise
 */
bool Rules::check_win() {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board_[i][0] != ' ' && 
            board_[i][0] == board_[i][1] && 
            board_[i][1] == board_[i][2]) {
            return true;
        }
    }

    // Check columns
    for (int j = 0; j < 3; ++j) {
        if (board_[0][j] != ' ' && 
            board_[0][j] == board_[1][j] && 
            board_[1][j] == board_[2][j]) {
            return true;
        }
    }

    // Check main diagonal
    if (board_[0][0] != ' ' && 
        board_[0][0] == board_[1][1] && 
        board_[1][1] == board_[2][2]) {
        return true;
    }

    // Check anti-diagonal
    if (board_[0][2] != ' ' && 
        board_[0][2] == board_[1][1] && 
        board_[1][1] == board_[2][0]) {
        return true;
    }

    return false;
}

/**
 * @brief Checks if the game has ended in a tie.
 * 
 * This method determines if all board positions are filled
 * and no player has won, indicating a tie/game draw.
 * 
 * @return bool True if the game is tied, false otherwise
 */
bool Rules::check_tie() {
    // Check if all cells are filled
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board_[i][j] == ' ') {
                return false; // Found an empty cell
            }
        }
    }
    
    // If we reach here, all cells are filled and no win was found
    return !check_win();
}

/**
 * @brief Resets the game state for a new game.
 * 
 * Clears any previous game state and prepares the rules engine
 * for a fresh game session.
 */
void Rules::reset_game() {
    // Reset the board to all empty spaces
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            board_[i][j] = ' ';
        }
    }
}

/**
 * @brief Places a mark at the specified position on the board.
 * 
 * This method updates the internal board representation with the given mark
 * at the specified position (0-8).
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param mark The mark ('X' or 'O') to place on the board
 */
void Rules::place_mark(int position, char mark) {
    if (position < 0 || position > 8) {
        return; // Invalid position
    }
    
    // Convert position (0-8) to row/column indices (0-2)
    int row = position / 3;
    int col = position % 3;
    
    // Place the mark if the cell is empty
    if (board_[row][col] == ' ') {
        board_[row][col] = mark;
    }
}