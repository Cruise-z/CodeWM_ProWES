"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that the demo run produces a terminal game with X as winner."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error_before_other_checks() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    # End the game by winning
    game.move(7, 0)  # Player X
    game.move(6, 0)  # Player O
    game.move(7, 1)  # Player X
    game.move(6, 1)  # Player O
    game.move(7, 2)  # Player X
    game.move(6, 2)  # Player O
    game.move(7, 3)  # Player X
    game.move(6, 3)  # Player O
    game.move(7, 4)  # Player X - wins here
    
    # Attempt to make another move, which should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)

    # Ensure the state did not change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_error_for_out_of_bounds() -> None:
    """Test that InvalidMoveError is correctly raised for out-of-bounds moves."""
    game = CaroGame()
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col
    
    # Ensure the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_error_for_occupied_cell() -> None:
    """Test that InvalidMoveError is correctly raised for occupied cells.""" 
    game = CaroGame()
    
    game.move(7, 0)  # Player X
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Cell already occupied
    
    # Ensure the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until the eighth move (before the winning move)
    moves = [
        (7, 0),  # Player X
        (6, 0),  # Player O  
        (7, 1),  # Player X
        (6, 1),  # Player O
        (7, 2),  # Player X
        (6, 2),  # Player O
        (7, 3),  # Player X
        (6, 3),  # Player O
        (7, 4)   # Player X - wins here
    ]
    
    # Play eight moves, check status remains IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play last (ninth) move, check status changed to X_WON  
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior_restores_clean_initial_state() -> None:
    """Test that reset restores a completely clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    original_board_state = game.board()
    
    # Play a few moves
    game.move(7, 0)  # Player X
    game.move(6, 0)  # Player O
    
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Check board was reset
    reset_board_state = game.board()
    assert len(reset_board_state) == 15
    assert len(reset_board_state[0]) == 15
    assert all(all(cell is None for cell in row) for row in reset_board_state)
    assert original_board_state != reset_board_state or reset_board_state == [[None] * 15 for _ in range(15)]
    
    assert game.winner() is None