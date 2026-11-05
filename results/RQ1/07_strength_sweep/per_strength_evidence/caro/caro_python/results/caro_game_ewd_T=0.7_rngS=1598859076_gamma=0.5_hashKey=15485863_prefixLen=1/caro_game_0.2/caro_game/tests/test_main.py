"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win conditions,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves to end it
    game = CaroGame()
    
    # Make moves to create a win for X
    moves_to_win = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - Win for X
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to override


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical sequence
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - Should win
    ]
    
    # Play first 8 moves - should not win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Final move should result in win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Create and play a game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS