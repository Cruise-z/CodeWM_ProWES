"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that the demo produces a terminal game state with X as winner."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error_before_other_checks() -> None:
    """Test that GameOverError is raised before other validation checks when game is over."""
    game = CaroGame(size=15, first_player=Player.X)
    # Play until game ends with a win
    game.move(7, 3)  # Player X
    game.move(6, 3)  # Player O
    game.move(7, 4)  # Player X
    game.move(6, 4)  # Player O
    game.move(7, 5)  # Player X
    game.move(6, 5)  # Player O
    game.move(7, 6)  # Player X
    game.move(6, 6)  # Player O
    game.move(7, 7)  # Player X - wins

    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_for_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row


def test_validation_precedence_invalid_move_error_for_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Player X places a stone
    # Try to place on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Should fail because cell is occupied
    # Ensure game state unchanged
    assert game.current_player() == Player.X  # Should still be X's turn


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the canonical seven-move horizontal sequence leading to a win on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    # Play first 8 moves, ensure no win
    game.move(7, 3)  # Player X
    assert game.status() == Status.IN_PROGRESS
    game.move(6, 3)  # Player O  
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 4)  # Player X
    assert game.status() == Status.IN_PROGRESS
    game.move(6, 4)  # Player O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 5)  # Player X
    assert game.status() == Status.IN_PROGRESS
    game.move(6, 5)  # Player O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 6)  # Player X
    assert game.status() == Status.IN_PROGRESS
    game.move(6, 6)  # Player O
    assert game.status() == Status.IN_PROGRESS
    # Ninth move - this one wins for Player X
    game.move(7, 7)  # Player X - wins horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior_restores_clean_initial_state() -> None:
    """Test that reset() empties board, clears history, and resets game to initial conditions."""
    game = CaroGame(size=15, first_player=Player.X)
    # Play a few moves first
    game.move(7, 3)  # Player X
    game.move(6, 3)  # Player O  
    game.move(7, 4)  # Player X
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.reset()
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X 
    assert game.winner() is None
    
    # Board should be completely clear
    current_board_state = game.board()
    expected_empty_board = [[None] * 15 for _ in range(15)]
    assert current_board_state == expected_empty_board