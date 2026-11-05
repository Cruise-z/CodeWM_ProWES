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

#include <gtest/gtest.h>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring by ensuring we can create objects and call methods
TEST(GameTest, BasicRuntimeWiring) {
    // Create game instance
    Game game;
    
    // Verify that the game can be instantiated without throwing exceptions
    EXPECT_NO_THROW(Game());
}

// Test one small core rule: checking if a player can place a mark
TEST(PlayerTest, PlaceMark) {
    Player player;
    
    // Verify that player can place a mark without throwing exceptions
    EXPECT_NO_THROW(player.place_mark(0));
}

// Test one small core rule: checking win condition
TEST(RulesTest, CheckWin) {
    Rules rules;
    
    // Verify that rules can be instantiated and check_win method can be called
    EXPECT_NO_THROW(rules.check_win());
}