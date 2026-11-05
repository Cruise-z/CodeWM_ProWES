"""Automated tests for the Caro game main demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Verify that run_demo constructs and executes the canonical nine-move demo correctly."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    # Verify final move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Verify that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Verify that InvalidMoveError is raised for out-of-bounds and occupied cells in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # negative col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # exceeds board limits
    
    # Make a valid move to get into IN_PROGRESS state
    game.move(0, 0)
    
    # Now test occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # already occupied


def test_canonical_nine_move_horizontal_win():
    """Verify that the canonical nine-move sequence produces an X win on the ninth move."""
    # Start fresh
    game = CaroGame(first_player=Player.X)
    
    # The sequence leading to X win:
    # (7, 2), (7, 1), (7, 3), (7, 0), (7, 4), (6, 0), (7, 5), (8, 0), (7, 6)
    moves = [
        (7, 2),  # X
        (7, 1),  # O
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (6, 0),  # O
        (7, 5),  # X
        (8, 0),  # O
        (7, 6),  # X (wins horizontally)
    ]
    
    # Check the game is IN_PROGRESS initially and no one has won yet
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Make each move and verify game remains IN_PROGRESS till last
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check before final move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS, f"Game should still be IN_PROGRESS after move {i+1}"
        # Check the win happens on the final move
        elif i == len(moves) - 1:
            assert game.status() == Status.X_WON, "Game should have ended in X_WON"
            
    # Ensure final player that won is X
    assert game.winner() == Player.X


def test_reset_behavior():
    """Verify that reset restores clean initial game state."""
    # First run demo to get a non-empty game
    demo_game = run_demo()
    assert demo_game.status() == Status.X_WON
    assert len(demo_game.history()) == 9
    assert demo_game.winner() is not None
    
    # Reset the game
    demo_game.reset()
    
    # Check all aspects of a newly reset game
    assert demo_game.status() == Status.IN_PROGRESS
    assert demo_game.winner() is None
    assert len(demo_game.history()) == 0
    
    # Check board should now be empty
    board = demo_game.board()
    assert board is not None
    # Check all cells are None in an initial 15x15 board
    assert all(
        all(cell is None for cell in row)
        for row in board
    )
    
    # Current player should match first player
    assert demo_game.current_player() == Player.X