"""Automated tests verifying the Caro game runtime and core rules.

This module contains protocol-level tests that verify:
- Runtime wiring through Main.run_demo()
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
    """Test that Main.run_demo() executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X (the winner)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to reach a win state
    moves = [
        (7, 6),  # X: First move
        (7, 7),  # O: Second move
        (7, 5),  # X: Third move
        (7, 8),  # O: Fourth move
        (7, 4),  # X: Fifth move
        (7, 9),  # O: Sixth move
        (7, 3),  # X: Seventh move
        (7, 10), # O: Eighth move
        (7, 2),  # X: Ninth move (wins horizontally)
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in a completed state
    assert game.status() != Status.IN_PROGRESS
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move again at same position


def test_canonical_nine_move_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win on the 9th move
    moves = [
        (7, 6),  # X: First move
        (7, 7),  # O: Second move
        (7, 5),  # X: Third move
        (7, 8),  # O: Fourth move
        (7, 4),  # X: Fifth move
        (7, 9),  # O: Sixth move
        (7, 3),  # X: Seventh move
        (7, 10), # O: Eighth move
        (7, 2),  # X: Ninth move (wins horizontally)
    ]
    
    # Play first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move, should result in a win
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history is correct
    assert len(game.history()) == 9
    assert game.history()[8].player == Player.X  # Last move was by X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    moves = [
        (7, 6),  # X: First move
        (7, 7),  # O: Second move
        (7, 5),  # X: Third move
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify state is restored to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None