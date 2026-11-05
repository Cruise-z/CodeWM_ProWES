"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo properly wires up the game and produces correct result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # After win, game stops


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # Creates an X_WON game
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""  
    game = CaroGame(first_player=Player.X)
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical sequence results in X win specifically on 9th move."""  
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no winner yet)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS

    # 9th move should result in X win  
    game.move(7, 4)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset clears board, history, and resets game state."""
    final_game = run_demo()  # Get finished game
    
    # Get initial state values
    expected_size = final_game.board().__len__() 
    expected_first_player = final_game.current_player()
    expected_history_length = final_game.history().__len__() 
    

    final_game.reset()

    # Verify board is cleared
    board_snapshot = final_game.board() 
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    assert len(board_snapshot) == expected_size
    assert len(board_snapshot[0]) == expected_size
    
    # Verify history is cleared
    assert len(final_game.history()) == 0

    # Verify state reset
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert final_game.current_player() == expected_first_player