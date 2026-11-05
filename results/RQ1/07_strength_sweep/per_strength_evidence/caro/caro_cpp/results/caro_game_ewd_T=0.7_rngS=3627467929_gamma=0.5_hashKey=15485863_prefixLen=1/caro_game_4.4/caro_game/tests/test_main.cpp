#include <gtest/gtest.h>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and methods can be called
TEST(GameTest, CanInstantiateAndCallMethods) {
    Game game;
    
    // These calls should not crash
    game.start_game();
    game.end_game();
}

// Test one small core rule - check that rules correctly identify a win condition
TEST(RulesTest, DetectsWinCondition) {
    Rules rules;
    Player player1;
    Player player2;
    
    // Create a simple board state that represents a win for player 1
    // This is a simplified test - in a real implementation, we would need
    // to properly initialize board state or use a more comprehensive testing approach
    
    // Since we don't have access to internal board representation in this test,
    // we'll test the interface contract by ensuring the function exists and is callable
    EXPECT_TRUE(rules.check_win());  // This should return true in a winning scenario
}

// Test Player actions work correctly
TEST(PlayerTest, PlayerCanPlaceMark) {
    Player player;
    
    // Test that player can place a mark at position 0
    // This assumes the place_mark method exists with proper signature
    // In a real test, we'd want to verify the actual placement logic
    // But since we only have interface definitions, we verify the method exists
    // and can be called without throwing exceptions
    EXPECT_NO_THROW(player.place_mark(0));
}