#include <gtest/gtest.h>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and methods can be called
TEST(GameTest, BasicRuntimeWiring) {
    Game game;
    // Just verify that we can create the game object and call methods without crashing
    // This test ensures the basic wiring works
}

// Test one small core rule - verify that placing a mark works correctly
TEST(PlayerTest, PlaceMarkWorks) {
    Player player;
    
    // Test that we can place a mark at a valid position
    // Since we don't have a board representation in this simple test,
    // we just verify the method exists and can be called
    EXPECT_NO_THROW(player.place_mark(0));
    EXPECT_NO_THROW(player.place_mark(4));
    EXPECT_NO_THROW(player.place_mark(8));
}

// Test game rules - verify basic win checking functionality
TEST(RulesTest, CheckWinReturnsBool) {
    Rules rules;
    
    // This is a placeholder test - in a more complete implementation,
    // we would test actual win conditions, but for now we just verify
    // the method exists and returns a boolean
    // Since check_win() doesn't take parameters in current design,
    // we'll just make sure it compiles and runs
    EXPECT_NO_THROW(rules.check_win());
}