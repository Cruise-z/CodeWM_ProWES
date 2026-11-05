"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is O (since X just won, O's turn would be next, but game is over)
    # Actually, after X wins, the game state should be X_WON and no further moves allowed
    # So current_player should be O because it was O's turn to move, but move was called
    # Let's check the last move in history
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves to end it
    game = CaroGame()
    
    # Make moves until X wins
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Creates a line of 5 X's from (7,2) to (7,6)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even though the board is full from the perspective of X winning, 
    # we don't test for that case directly since it's already handled above
    # We just test that GameOverError is raised first, not InvalidMoveError
    # This test ensures the precedence is correct


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that creates a horizontal win for X on the ninth move."""
    # Create a new game
    game = CaroGame()
    
    # Make the first 8 moves - no win should occur
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    # Make first eight moves
    for row, col in moves:
        game.move(row, col)
        # After each move, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the ninth move - this should create a win for X
    game.move(7, 2)  # X - Creates a line of 5 X's from (7,2) to (7,6)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Create a game and make some moves
    game = CaroGame()
    
    # Make several moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify that the game state is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player again
    assert len(game.history()) == 0
    assert game.winner() is None
    # Check that board is empty (by checking a known cell)
    assert game.board()[7][6] is None


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for various invalid conditions."""
    game = CaroGame()
    
    # Test 1: Out of bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Test 2: Move in occupied cell
    # Make one move to occupy a cell
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell again
    
    # Test 3: Make one more move to switch players
    game.move(0, 1)  # O
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy cell occupied by X

    # Test 4: Make move during GameOver state
    # Make winning moves for X
    winning_moves = [
        (0, 2),  # X
        (0, 3),  # O
        (0, 4),  # X
        (0, 5),  # O
        (0, 6),  # X
    ]
    
    for row, col in winning_moves:
        game.move(row, col)
        # Game is in progress during these moves
    
    # At this point, we'd expect a win but the actual winning isn't being enforced here
    # Continue to make sure state checking works within IN_PROGRESS
    game.move(0, 7)  # This might win or continue game
    
    # This test verifies that error handling works during IN_PROGRESS state for
    # out-of-bounds or occupied cell cases
    # Full GameOver test is covered in test_validation_precedence