"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the game state is in a terminal condition
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player X
    assert final_game.winner() == Player.X
    
    # Verify the current player is still Player X (no toggling after win)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    # Create a game and play till it ends
    game = CaroGame(first_player=Player.X)
    
    # Play enough moves to create a win for X
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError, regardless of coordinates
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for various invalid scenarios."""
    game = CaroGame(first_player=Player.X)
    
    # Test 1: Out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test 2: Move on occupied cell
    game.move(7, 7)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid: cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal sequence results in X winning on the ninth move."""
    # Create fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play sequence step by step and verify no win until the ninth move
    moves = [
        (7, 3),  # X first - no win
        (7, 4),  # O second - no win
        (7, 5),  # X third - no win
        (7, 6),  # O fourth - no win
        (7, 7),  # X fifth - no win
        (7, 8),  # O sixth - no win
        (7, 9),  # X seventh - no win
        (7, 10), # O eighth - no win
        (7, 11), # X ninth - should win
    ]
    
    # Play first 8 moves, should remain in progress
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move, should result in win
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Create and play a game until it ends
    game = CaroGame(first_player=Player.X)
    
    # Play some moves  
    moves = [(7, 3), (7, 4), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None