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
#include "Board.h"
#include <vector>

bool Rules::check_win(const Board& board) {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board.get_position(i, 0) != 0 &&
            board.get_position(i, 0) == board.get_position(i, 1) &&
            board.get_position(i, 1) == board.get_position(i, 2)) {
            return true;
        }
    }

    // Check columns
    for (int j = 0; j < 3; ++j) {
        if (board.get_position(0, j) != 0 &&
            board.get_position(0, j) == board.get_position(1, j) &&
            board.get_position(1, j) == board.get_position(2, j)) {
            return true;
        }
    }

    // Check diagonals
    if (board.get_position(0, 0) != 0 &&
        board.get_position(0, 0) == board.get_position(1, 1) &&
        board.get_position(1, 1) == board.get_position(2, 2)) {
        return true;
    }

    if (board.get_position(0, 2) != 0 &&
        board.get_position(0, 2) == board.get_position(1, 1) &&
        board.get_position(1, 1) == board.get_position(2, 0)) {
        return true;
    }

    return false;
}

bool Rules::check_draw(const Board& board) {
    // Check if all positions are filled
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board.get_position(i, j) == 0) {
                return false; // Found an empty position
            }
        }
    }

    // If we reach here, all positions are filled
    // Check if there's a winner (should not happen if it's a draw)
    return !check_win(board);
}