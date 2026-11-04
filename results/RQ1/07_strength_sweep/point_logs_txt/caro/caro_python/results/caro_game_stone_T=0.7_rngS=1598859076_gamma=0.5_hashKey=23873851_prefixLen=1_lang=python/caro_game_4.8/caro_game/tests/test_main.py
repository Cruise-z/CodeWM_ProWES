"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring and the canonical nine-move horizontal X win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS
- Reset behavior restoring clean game state
- Error path handling
"""

import pytest

from caro import CaroGame, Player, Status, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    x_moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (6, 3), (8, 3), (6, 7), (8, 7)]
    for row, col in x_moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Try to move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to move to same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win pattern results in X winning on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win expected
    x_moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (6, 3), (8, 3), (6, 7)]
    for row, col in x_moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS

    # Play 9th move - should result in X win
    game.move(8, 7)
    
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    x_moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (6, 3), (8, 3), (6, 7), (8, 7)]
    for row, col in x_moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Perform reset
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None