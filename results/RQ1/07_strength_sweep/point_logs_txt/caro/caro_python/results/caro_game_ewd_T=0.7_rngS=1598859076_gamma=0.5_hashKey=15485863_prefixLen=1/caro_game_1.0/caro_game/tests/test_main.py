"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game,
including runtime wiring, validation precedence, canonical nine-move
horizontal win, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board is not empty
    board_state = final_game.board()
    assert any(any(cell is not None for cell in row) for row in board_state)


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a few valid moves to get into a playing state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Test GameOverError is raised before any other validation when game is over
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Now create a new game and test InvalidMoveError for out-of-bounds
    game2 = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Out of bounds
    
    # Test InvalidMoveError for occupied cell
    game3 = CaroGame(first_player=Player.X)
    game3.move(7, 5)  # X
    with pytest.raises(InvalidMoveError):
        game3.move(7, 5)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 5),  # X first
        (7, 6),  # O second
        (7, 4),  # X third
        (7, 7),  # O fourth
        (7, 3),  # X fifth
        (7, 8),  # O sixth
        (7, 2),  # X seventh
        (7, 9),  # O eighth
        (7, 1),  # X ninth - creates five in a row horizontally
    ]
    
    # Play through all moves except the last one
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Each move except the last one should not result in a win
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should be updated correctly
        assert len(game.history()) == i + 1
    
    # Make the final move that should result in a win
    game.move(7, 1)
    
    # The game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9
    
    # The last move in history should be the winning move
    assert game.history()[-1] == Move(7, 1, Player.X)


def test_reset_behavior() -> None:
    """Test that reset properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # The first player should be restored correctly
    assert game._first_player == Player.X  # pylint: disable=protected-access