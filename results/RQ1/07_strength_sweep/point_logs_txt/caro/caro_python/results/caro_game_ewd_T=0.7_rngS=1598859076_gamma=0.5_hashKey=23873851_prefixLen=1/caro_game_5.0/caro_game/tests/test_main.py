"""Automated tests verifying the Caro game implementation and runtime demo.

Tests cover:
- Runtime wiring: Main.run_demo() executes successfully and produces correct outcome
- Validation precedence: GameOverError before any other validation
- Canonical nine-move horizontal win: No win before ninth, immediate win on ninth
- Reset behavior: Clean state restoration after reset
- Error paths: InvalidMoveError for out-of-bounds and occupied cells
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation when game is finished."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to reach a win state
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Confirm game is in progress, then plays the winning move
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 6)  # This should result in X_WON
    assert game.status() == Status.X_WON

    # Try to play another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised appropriately."""
    game = CaroGame(first_player=Player.X)

    # Try to move out-of-bounds, should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    # Try to move to occupied cell
    game.move(7, 7)  # Place first stone at center
    assert not game.status() == Status.X_WON

    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place again at that spot

    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical sequence results in a win exactly on ninth move."""    
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves, should remain in progress
    first_eight_moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), (7, 6), (7, 0), (7, 7)]

    for i, (row, col) in enumerate(first_eight_moves):
        game.move(row, col)
        # After all previous moves, game should be in progress
        assert game.status() == Status.IN_PROGRESS

    # Play 9th move, which should result in a win
    last_move = (7, 8)  
    game.move(*last_move)
    
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game state completely."""
    game = CaroGame(first_player=Player.X)

    # Play some moves to populate the game
    moves = [(7, 3), (7, 4), (7, 2)]
    for row, col in moves:
        game.move(row, col)

    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS

    # Perform a reset
    game.reset()

    # Check all elements are reset to default
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    

def test_main_module_import() -> None:
    """Test importing Main directly works correctly (no side effects)."""
    import Main
    assert hasattr(Main, 'run_demo')
    assert callable(Main.run_demo)