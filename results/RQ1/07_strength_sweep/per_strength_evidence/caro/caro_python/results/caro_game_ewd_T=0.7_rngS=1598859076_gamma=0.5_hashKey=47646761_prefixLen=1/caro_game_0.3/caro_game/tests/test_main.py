"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the canonical demo
    final_game = run_demo()
    
    # Verify the final state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a few valid moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Try to make a move when game is already over (should raise GameOverError)
    # But we need to make the game end first
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should cause X to win
    
    # Now game should be over, so any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Test that invalid moves during IN_PROGRESS still raise InvalidMoveError
    # Create a new game for this test
    game2 = CaroGame()
    game2.move(7, 3)  # Make a valid move
    
    # Try to play out of bounds
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Out of bounds row
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game2.move(7, 3)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame()
    
    # Sequence of moves that should lead to X win on the 9th move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11)  # X - should win here
    ]
    
    # Play moves one by one and check that game remains in progress until last move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is in progress before the last move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # Last move should result in X win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset properly restores the game to initial state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make several moves to change the game state
    original_game.move(7, 3)
    original_game.move(7, 4)
    original_game.move(7, 5)
    
    # Reset the game
    original_game.reset()
    
    # After reset, game should be back to initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    assert len(original_game.history()) == 0
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_game_over_error_raised_after_win():
    """Test that GameOverError is raised after a player wins."""
    game = CaroGame()
    
    # Execute the canonical sequence that leads to a win
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11)  # X - should win here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Any subsequent move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test various InvalidMoveError conditions."""
    game = CaroGame()
    
    # Try to move on an occupied cell
    game.move(7, 3)
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Cell already occupied
    
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large