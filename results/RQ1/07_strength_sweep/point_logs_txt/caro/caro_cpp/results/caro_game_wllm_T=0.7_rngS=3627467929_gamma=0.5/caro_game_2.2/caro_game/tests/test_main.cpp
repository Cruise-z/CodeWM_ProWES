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

#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Verify that the game can be constructed and methods can be called
        // without throwing exceptions
        try {
            game.start_game();
            game.end_game();
        } catch (...) {
            std::cerr << "Runtime wiring test failed: Exception thrown during game lifecycle\n";
            return 1;
        }
    }

    // Test one small core rule: check_win functionality
    {
        Player player1;
        Player player2;
        Rules rules;
        
        // Test that a new game has no winner
        assert(!rules.check_win());
        
        // Test placing marks and checking for win
        player1.place_mark(0);
        player2.place_mark(1);
        player1.place_mark(3);
        player2.place_mark(4);
        player1.place_mark(6); // This should result in a win
        
        // After placing marks, we expect a win
        assert(rules.check_win());
        
        std::cout << "All tests passed!\n";
    }

    return 0;
}