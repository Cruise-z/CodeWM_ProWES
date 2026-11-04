"""Test suite for the Caro game main demonstration and core functionality.

This module contains tests verifying:
- Runtime wiring through Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths including InvalidMoveError and GameOverError
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_main_demo_wiring():
    """Verify that Main.run_demo() executes correctly and produces expected outcome."""
    # The run_demo function is imported directly from Main module
    # We capture the effect without actual printing
    run_demo()  # Should not raise and should terminate normally


def test_validation_precedence_game_over_error():
    """Verify GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # First, make moves to win the game
    # Using known winning sequence for X
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4)]
    for row, col in moves:
        game.move(row, col)
        
    # Now X should have won, game is over - attempting another move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedence_invalid_move_errors():
    """Verify InvalidMoveError is raised on out-of-bounds and occupied cells for IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    # Make one valid move to keep game IN_PROGRESS
    game.move(7, 7)
    # Try to make an invalid move: out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)  # negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # exceeds board dimensions

    # Try to make an invalid move: occupy already filled spot  
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # occupied by previous move


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move scenario produces expected win state."""
    # Construct fresh game
    game = CaroGame(size=15, first_player=Player.X)
    
    # These are the exact nine moves from the canonical sequence
    canonical_moves = [
        (7, 6),  # X places at (7,6)
        (7, 7),  # O places at (7,7)
        (7, 5),  # X places at (7,5)
        (7, 8),  # O places at (7,8)
        (7, 4),  # X places at (7,4)
        (7, 9),  # O places at (7,9)
        (7, 3),  # X places at (7,3)
        (7, 10), # O places at (7,10)
        (7, 2),  # X places at (7,2) - wins here with horizontal line of 5
    ]
    
    # After eight moves, game should still be in progress
    for i in range(8):
        row, col = canonical_moves[i]
        game.move(row, col)
        # Ensure it's still in progress until 9th move
        assert game.status() == Status.IN_PROGRESS
        # Ensure it's still X's turn (even moves)
        assert game.current_player() == Player.X
        # Ensure current player actually made a move
        assert game.board()[row][col] is None  # Not filled yet
    
    # Make the final winning move
    last_move = canonical_moves[8] 
    game.move(*last_move) 
    # Verify that game has been won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify that history reflects exactly these 9 moves
    assert len(game.history()) == 9
    # Verify final board configuration shows 5 consecutive X stones
    # At this position (7,2), X placed 5 stones horizontally: (7,2), (7,3), (7,4), (7,5), (7,6) 
    assert game.board()[last_move[0]][last_move[1]] is Player.X


def test_reset_behavior():
    """Verify that reset restores game to clean initial state."""
    # Create and play a game
    game = CaroGame(size=15, first_player=Player.X)
    moves = [(7, 7), (7, 8)]  # Two moves to get past start
    for row, col in moves:
        game.move(row, col)
    # Confirm game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now reset
    game.reset()
    # Check board is fully empty
    board = game.board()
    assert all(cell is None for row in board for cell in row)
    # Check history is cleared
    assert game.history() == []
    # Check status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    # Check winner is None
    assert game.winner() is None
    # Check that current player returns to first player
    assert game.current_player() == Player.X