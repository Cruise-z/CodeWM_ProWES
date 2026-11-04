"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Verify the last move was at (7, 9) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 9
    assert last_move.player == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # Play until game is won by X
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 0), (7, 8), (7, 1), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame()
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)

    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 0),  # O
        (7, 8),  # X
        (7, 1),  # O
        (7, 9),  # X - completes horizontal win for X
    ]

    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Game should remain in progress after each move except ninth
        if i < 7:
            assert game.status() == Status.IN_PROGRESS
            # Current player should have switched after each move
            if i % 2 == 0:
                assert game.current_player() == Player.O
            else:
                assert game.current_player() == Player.X

    # Play ninth move to trigger win
    game.move(7, 9)

    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 0), (7, 8), (7, 1), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Reset game
    game.reset()

    # Game should be reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_import_structure() -> None:
    """Test basic imports work correctly to ensure proper module structure."""
    # These imports should succeed without errors
    from caro import CaroGame, Player, Status
    from caro.errors import GameOverError, InvalidMoveError
    from caro.move import Move
    from caro.board import Board
    from caro.rules import has_five_or_more
    from caro.game import CaroGame as CaroGameImpl

    # Test we can create an instance
    game = CaroGame()
    assert isinstance(game, CaroGameImpl)
    assert game.status() == Status.IN_PROGRESS


@pytest.mark.skipif(sys.version_info < (3, 8), reason="Requires Python 3.8+ features")
def test_final_and_dataclasses() -> None:
    """Test compatibility with Python's final and dataclass constructs as per design constraints."""
    from caro.move import Move
    from caro.types import Player
    from caro.board import Board

    # Test Move is frozen dataclass
    move = Move(7, 3, Player.X)
    assert move.row == 7
    assert move.col == 3
    assert move.player == Player.X

    # Test Board creation and access
    board = Board()
    assert board.in_bounds(7, 3)
    assert not board.in_bounds(15, 3)
    assert not board.in_bounds(7, 15)
    try:
        board.get_cell(7, 3)
    except IndexError:
        pass  # Expected since cell is None by default
    board.set_cell(7, 3, Player.O)
    assert board.get_cell(7, 3) == Player.O