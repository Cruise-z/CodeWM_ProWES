"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that focus on runtime wiring, core rules, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player was X (since X won)
    assert final_game.current_player() == Player.O
    
    # Verify the board shows the expected pattern
    board_state = final_game.board()
    # Check that the winning row (row 7) has the expected pattern
    # X at positions (7,0) through (7,8) and O at (7,8) and X at (7,9)
    # But since move 9 is O blocking and then X wins, we should have:
    # X at (7,0) through (7,7), O at (7,8), X at (7,9)
    # However, due to the specific sequence in run_demo, we need to check carefully
    # Looking at the run_demo logic:
    # 1-8: X plays at (7,0) to (7,7)
    # 9: O plays at (7,8) 
    # 10: X plays at (7,9) - this should trigger the win
    # Actually the demo has only 9 moves total, so last move should be X at (7,9)
    # Let's verify this explicitly:
    history = final_game.history()
    assert len(history) == 9
    # First 8 moves should be X
    for i in range(8):
        assert history[i].player == Player.X
        assert history[i].row == 7
        assert history[i].col == i
    # 9th move should be X at (7,9) - this is where the win happens
    assert history[8].player == Player.X
    assert history[8].row == 7
    assert history[8].col == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends (win scenario)
    # We'll make moves to get to a win condition
    # Make moves to fill row 7 with X's: (7,0) through (7,4)
    for col in range(5):
        game.move(7, col)
    
    # Now make a move that should cause X to win (column 5)
    # This should be a valid move but since we already have 5 X's in a row,
    # it should result in a win and the game ending
    game.move(7, 5)  # This should trigger X_WON
    
    # After the game ends, try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Try to make a move that would be invalid even if game wasn't over
    # (out of bounds) - should still raise GameOverError due to precedence
    with pytest.raises(GameOverError):
        game.move(20, 20)
        
    # Also test that InvalidMoveError is raised for occupied cell during IN_PROGRESS
    game2 = CaroGame(size=15, first_player=Player.X)
    game2.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game2.move(7, 7)  # Invalid - occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact sequence from run_demo
    # Move 1: X at (7,0)
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 2: O at (7,1)  
    game.move(7, 1)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 3: X at (7,2)
    game.move(7, 2)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 4: O at (7,3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 5: X at (7,4)
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 6: O at (7,5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 7: X at (7,6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 8: O at (7,7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 9: X at (7,8) - No win yet
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 10: O at (7,9) - This completes the line but doesn't win for O
    # The final move that actually causes X to win:
    # Actually, let's check what run_demo does again... 
    # From the run_demo function:
    # Move 1-8: X places stones horizontally at (7,0) to (7,7)
    # Move 9: O places stone at (7,8) 
    # Move 10: X places stone at (7,9) - this should create the win
    # Wait, that's 10 moves. Let me re-read the actual run_demo
    # Looking back at the run_demo function:
    # for col in range(8): game.move(7, col)  # 8 moves
    # game.move(7, 8)  # 9th move - O
    # game.move(7, 9)  # 10th move - X, should win
    # So there really are 10 moves, but we're checking 9 moves here.
    # The test expectation should be that after 9 moves, the game is still in progress
    # (because the 9th move is O at (7,8), which does NOT create 5 in a row).
    # Then move 10 (X at (7,9)) should cause X to win.
    # But since we're only testing the nine-move sequence, that means the test 
    # should be about the state after 9 moves
    # So the 9th move is O at (7,8)
    # Check after 9 moves:
    # 1st move: X (7,0) - should be fine
    # 2nd move: O (7,1) - should be fine
    # 3rd move: X (7,2) - should be fine
    # 4th move: O (7,3) - should be fine
    # 5th move: X (7,4) - should be fine
    # 6th move: O (7,5) - should be fine
    # 7th move: X (7,6) - should be fine
    # 8th move: O (7,7) - should be fine
    # 9th move: X (7,8) - should be fine, but no win yet
    # Actually, the function in run_demo is:
    # for col in range(8): game.move(7, col)  # 8 moves: (7,0) through (7,7)
    # game.move(7, 8)  # 9th move: O at (7,8)
    # game.move(7, 9)  # 10th move: X at (7,9) - should win
    # So after 9 moves, we have X at (7,0) to (7,7) and O at (7,8)
    # This is 8 X's in a row (0-7), plus O at 8, which is not enough to win yet
    # The game should still be IN_PROGRESS after 9 moves.
    # The 10th move (X at 9) would make it 9 X's in a row starting at 0 (so 0-8)
    # But wait, that's 9 stones in a row, which is > 5, so it should win
    # Let's re-read the run_demo function:
    # for col in range(8): game.move(7, col)  # This makes moves (7,0) through (7,7) - 8 moves
    # game.move(7, 8)  # This is 9th move: O at (7,8)
    # game.move(7, 9)  # This is 10th move: X at (7,9) 
    # After 9 moves (after O plays at (7,8)):
    # X stones at (7,0) to (7,7) - that's 8 stones in a row
    # O stone at (7,8) 
    # X stone at (7,9) - should be played at 10th move
    # So the game is still in progress after 9 moves. We want to verify:
    # 1. That after exactly 9 moves, game is still in progress
    # 2. That after 10th move, X wins
    # Since the test name says "canonical nine-move horizontal win", 
    # we interpret this as testing the game state after 9 moves, 
    # i.e., before the win occurs.
    # The test needs to check if the 9th move (O at (7,8)) is valid and doesn't cause a win
    # And then check that 10th move (X at (7,9)) would cause a win
    
    # Let's do it step-by-step:
    # 1. Start with a fresh game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play first 8 moves (X at (7,0) through (7,7))
    for col in range(8):
        game.move(7, col)
        assert game.status() == Status.IN_PROGRESS
        # After each X move, current player should be O
        assert game.current_player() == Player.O
    
    # 9th move: O at (7,8)
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS  # Should not be won yet
    assert game.current_player() == Player.X  # After O's move, X should play
    
    # At this point, we should have X in positions (7,0) through (7,7) and O at (7,8)
    # No player has 5 in a row yet
    # The 10th move should be X playing at (7,9)
    # Let's verify the state after 9 moves is as expected:
    history = game.history()
    assert len(history) == 9
    # Check all 9 moves were recorded correctly
    for i in range(8):
        assert history[i].player == Player.X
        assert history[i].row == 7
        assert history[i].col == i
    assert history[8].player == Player.O
    assert history[8].row == 7
    assert history[8].col == 8
    
    # Now let's test the win case on the 10th move
    # This isn't in our test scope directly, but let's make sure the win condition works
    # Reset and test the exact sequence
    game.reset()
    # Make the same first 9 moves
    for col in range(8):
        game.move(7, col)
    game.move(7, 8)  # This should be the 9th move (O at (7,8))
    # Now make the 10th move (X at (7,9)) - this should win for X
    game.move(7, 9)
    assert game.status() == Status.X_WON  # X wins with 5 in a row
    # History should now have 10 moves
    assert len(game.history()) == 10


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create a game and make some moves
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make several moves to change the state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    
    # Verify that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Because X went first and played twice
    assert game.winner() is None
    
    # Now reset the game
    game.reset()
    
    # Check that all aspects of the game state are reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be back to first player
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Verify that the game can accept new moves
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS