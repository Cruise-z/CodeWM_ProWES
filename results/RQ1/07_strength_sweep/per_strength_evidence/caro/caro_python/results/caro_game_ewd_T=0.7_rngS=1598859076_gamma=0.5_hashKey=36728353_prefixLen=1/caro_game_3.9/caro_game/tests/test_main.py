"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import, construct, run demo, assert final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Next player would be O


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)  # X wins on move 9
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(2, 2)
    
    # Out of bounds should raise InvalidMoveError on a completed game
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Occupied cell should raise InvalidMoveError on a completed game
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame(first_player=Player.X)
    
    # Moves 1-8: X plays horizontally in top row (0,0) through (0,7)
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), (1, 0), (1, 1), (1, 2)]
    
    for i, (row, col) in enumerate(moves, 1):
        game.move(row, col)
        # Verify status remains in progress until win
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # After 8 moves, status should be in progress since no win
            assert game.status() == Status.IN_PROGRESS
    
    # On move 9: X wins by playing (0,8) forming five in a row
    game.move(0, 8)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history count
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 0
    assert history[-1].col == 8
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test reset behavior restores clean initial state."""
    original_game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2)]
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify non-empty state
    assert len(original_game.history()) > 0
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    
    # Reset
    original_game.reset()
    
    # Verify clean state
    assert len(original_game.history()) == 0
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    
    # Verify board is empty
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_out_of_bounds_move() -> None:
    """Test InvalidMoveError for out-of-bounds moves in an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # These moves should be invalid
    invalid_moves = [
        (-1, 0),      # negative row
        (0, -1),      # negative column
        (15, 0),      # exceed row boundary
        (0, 15),      # exceed column boundary
    ]
    
    for row, col in invalid_moves:
        with pytest.raises(InvalidMoveError):
            game.move(row, col)
        
        # State should remain unchanged after invalid move attempt
        assert game.status() == Status.IN_PROGRESS


def test_occupied_cell_move() -> None:
    """Test InvalidMoveError for occupied cell moves in an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Occupy a cell
    game.move(0, 0)
    
    # Try to occupy the same cell again
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # State should remain unchanged after invalid move attempt
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1