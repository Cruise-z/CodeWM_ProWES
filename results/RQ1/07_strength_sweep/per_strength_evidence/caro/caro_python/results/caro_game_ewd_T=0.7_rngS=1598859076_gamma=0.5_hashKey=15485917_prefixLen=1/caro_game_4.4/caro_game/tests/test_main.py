"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs correctly and ends with X_WON status."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedenceGameOverError_before_other_checks() -> None:
    """Test GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play until game ends in a win
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O
    game.move(7, 1)  # Player X
    game.move(8, 1)  # Player O
    game.move(7, 2)  # Player X
    game.move(8, 2)  # Player O
    game.move(7, 3)  # Player X
    game.move(8, 3)  # Player O
    game.move(7, 4)  # Player X - wins here
    
    # Attempt to make another move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError on out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move outside board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col


def test_validation_precedence_invalid_move_occupied_cell() -> None:
    """Test InvalidMoveError on occupied cell moves during IN_PROGRESS game.""" 
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 0)  # Player X
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal sequence to achieve X win."""
    game = CaroGame()
    
    # Before any moves, game is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Play first move (Player X)
    game.move(7, 0)  # Player X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Play second move (Player O)
    game.move(8, 0)  # Player O
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Continue playing...
    game.move(7, 1)  # Player X
    game.move(8, 1)  # Player O
    game.move(7, 2)  # Player X
    game.move(8, 2)  # Player O
    game.move(7, 3)  # Player X
    game.move(8, 3)  # Player O
    
    # Before last (9th) move, game remains in progress
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # 9th move - player X wins horizontally
    game.move(7, 4)  # Player X - wins here
    
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Final player is X because winner was assigned without toggling
    assert game.current_player() == Player.X
    

def test_reset_behavior_restores_clean_initial_state() -> None:
    """Test reset restores empty board and clean state."""
    game = CaroGame()
    
    # Play a few moves first
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O
    
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_snapshot = game.board()
    assert all(all(cell is None for cell in row) for row in board_snapshot)
    
    
def test_move_history_contains_correct_moves() -> None:
    """Test the history captures all correct moves."""
    game = CaroGame()
    
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O
    
    history = game.history()
    
    assert len(history) == 2
    assert history[0].row == 7
    assert history[0].col == 0
    assert history[0].player == Player.X
    
    assert history[1].row == 8
    assert history[1].col == 0
    assert history[1].player == Player.O


def test_board_snapshot_is_isolated() -> None:
    """Test that modifying returned board snapshot does not affect internal state."""
    game = CaroGame()
    game.move(7, 0)  # Player X
    
    snapshot = game.board()
    
    # Mutate the snapshot
    snapshot[7][0] = Player.O
    
    # Internal board should still be unchanged
    assert game.board()[7][0] == Player.X
    
    # But we're allowed to pass the snapshot around since we're not mutating internals