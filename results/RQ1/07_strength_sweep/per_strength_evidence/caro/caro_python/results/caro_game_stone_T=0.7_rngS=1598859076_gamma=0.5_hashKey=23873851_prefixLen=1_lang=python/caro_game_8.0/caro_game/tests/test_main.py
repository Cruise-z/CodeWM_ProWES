"""Automated tests for the Caro game implementation and runtime demo.

Verifies:
- Runtime wiring: Main.run_demo() executes successfully and returns
  expected game state
- Core behaviors: canonical win, validation precedence, reset
- Error paths: InvalidMoveError and GameOverError under correct conditions
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo executes successfully and produces correct outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    assert final_game.current_player() == Player.O  # Opponent's turn


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # Ends with X win
    assert game.status() == Status.X_WON

    # Try to move again - should raise GameOverError regardless
    # of coordinates or cell occupation
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds move while game in progress."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board edge
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board edge
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Beyond board edge

    
def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError for playing on occupied cell while game in progress."""    
    game = CaroGame(first_player=Player.X)
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to play on that occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win_on_ninth() -> None:
    """Test canonical horizontal X win occurs exactly on ninth move."""    
    game = CaroGame(first_player=Player.X)
    
    # Sequence of nine positions making horizontal line of 5
    winning_sequence = [
        (7, 0),  # Turn 1: X
        (6, 0),  # Turn 2: O
        (7, 1),  # Turn 3: X
        (6, 1),  # Turn 4: O
        (7, 2),  # Turn 5: X
        (6, 2),  # Turn 6: O
        (7, 3),  # Turn 7: X
        (6, 3),  # Turn 8: O
        (7, 4),  # Turn 9: X - wins
    ]
        
    expected_statuses = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON  # Fourth X wins
    ]
        
    for i, (row, col) in enumerate(winning_sequence):
        game.move(row, col)
        assert game.status() == expected_statuses[i]
                
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game state completely."""
    # Start with a demo
    init_game = run_demo()
    assert init_game.status() == Status.X_WON
    
    # Perform a full reset
    init_game.reset()

    # Verify board is fresh
    matrix = init_game.board() 
    for r in matrix:
        for cell in r:
            assert cell is None
            
    assert len(init_game.history()) == 0
    assert init_game.winner() is None
    assert init_game.status() == Status.IN_PROGRESS
    assert init_game.current_player() == Player.X  # Back to first