"""Automated tests for the Caro game implementation.

This module verifies the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn, but game ended


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a move to end the game
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should cause X to win
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(20, 20)  # Out of bounds


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make the first eight moves (no win)
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each of the first 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that causes X to win
    game.move(7, 10)  # This completes a horizontal line of 5 for X
    
    # After the ninth move, X should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the state
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # X wins
    
    # Verify the game is in a terminal state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # 15 is out of bounds for 15x15 board
    
    # Test move on occupied cell
    game.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Cell already occupied
    
    # Test that valid moves still work after error conditions
    game.move(6, 6)  # This should succeed
    assert game.current_player() == Player.O


def test_first_player_setting():
    """Test that first_player parameter works correctly."""
    game = CaroGame(first_player=Player.O)
    
    # First player should be O
    assert game.current_player() == Player.O
    
    # Make a move, should be O's turn
    game.move(7, 6)
    
    # Now it should be X's turn
    assert game.current_player() == Player.X
    
    # Play until win
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)
    
    # X should win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X