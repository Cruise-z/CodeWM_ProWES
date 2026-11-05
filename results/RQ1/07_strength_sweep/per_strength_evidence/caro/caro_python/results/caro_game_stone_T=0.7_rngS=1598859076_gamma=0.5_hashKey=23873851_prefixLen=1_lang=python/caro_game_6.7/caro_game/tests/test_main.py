"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring and the canonical demo sequence
- Validation precedence (GameOverError before others)
- InvalidMoveError for out-of-bounds and occupied cells
- Canonical nine-move horizontal X win
- Reset behavior restoring clean game state
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo produces a game with correct final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation."""
    game = run_demo()  # This should result in X_WON
    assert game.status() == Status.X_WON

    # Trying to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move to get to a state where we can test occupied
    game.move(0, 0)
    
    # Try to move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical sequence results in X winning on ninth move."""    
    game = CaroGame(first_player=Player.X)
    
    # Play first four moves (no win expected)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
    ]
    for r, c in moves:
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS

    # Eighth move should not result in a win
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS

    # Play 9th and final move, should result in X win
    game.move(7, 8)
    
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    # Start with a demo
    final_game = run_demo()
    assert len(final_game.history()) == 9
    assert final_game.status() == Status.X_WON

    # Call reset
    final_game.reset()

    # Verify state is restored
    assert len(final_game.history()) == 0
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert final_game.current_player() == Player.X
    
    board_snapshot = final_game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None