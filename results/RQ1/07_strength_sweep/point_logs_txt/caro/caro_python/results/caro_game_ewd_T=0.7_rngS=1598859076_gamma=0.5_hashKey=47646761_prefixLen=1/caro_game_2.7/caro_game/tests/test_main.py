"""Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py's demo runs correctly and produces expected outcome."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board has the expected pattern
    board_state = final_game.board()
    
    # Check that the winning row (row 7) has X pieces in columns 6-10
    for col in range(6, 11):
        assert board_state[7][col] == Player.X
    
    # Check that the other row (row 6) has O pieces in columns 6-9
    for col in range(6, 10):
        assert board_state[6][col] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # First, play until game ends (X wins)
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point the game should be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError regardless of coordinates
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Trying to make another move with invalid coordinates should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell raises InvalidMoveError
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence specifically."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Play the first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # On the 9th move, X should win
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make a few moves to change the state
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify the game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None
    
    # Make a new move to ensure game still works after reset
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X


def test_game_over_after_draw():
    """Test that GameOverError is raised after a draw."""
    # Create a game with small board to force early draw
    game = CaroGame(size=3)
    
    # Fill the board to create a draw
    moves_to_fill = [
        (0, 0), (0, 1), (0, 2),
        (1, 0), (1, 1), (1, 2),
        (2, 0), (2, 1), (2, 2)
    ]
    
    for row, col in moves_to_fill:
        game.move(row, col)
    
    # Game should be a draw
    assert game.status() == Status.DRAW
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_first_player_setting():
    """Test that setting first player works correctly."""
    game = CaroGame(first_player=Player.O)
    
    # Current player should be O initially
    assert game.current_player() == Player.O
    
    # Make a move - O plays
    game.move(7, 7)
    
    # Next player should be X
    assert game.current_player() == Player.X
    
    # Reset and verify first player is restored
    game.reset()
    assert game.current_player() == Player.O