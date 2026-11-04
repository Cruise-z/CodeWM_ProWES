"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, and reset functionality of the Caro game
through protocol-compliant, deterministic tests.
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify the final board shows X winning horizontally
    board_state = game.board()
    # Check that the winning row (row 7) has X in positions 3-7
    for col in range(3, 8):
        assert board_state[7][col] == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This should result in X_WON
    # Try to make a move after game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    # Verify state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Make first valid move
    game.move(7, 7)
    # Try to occupy same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # Verify state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to horizontal win for X on ninth move
    moves = [
        (7, 3),  # X first
        (8, 3),  # O second
        (7, 4),  # X third
        (8, 4),  # O fourth
        (7, 5),  # X fifth
        (8, 5),  # O sixth
        (7, 6),  # X seventh
        (8, 6),  # O eighth
        (7, 7),  # X ninth - wins horizontally
    ]
    
    # Play first 8 moves, should be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # After odd moves by X, X is current player; after even by O, O is current
        if (i + 1) % 2 == 1:  # Odd-numbered move (1st, 3rd, 5th, 7th) - should be X's turn
            assert game.current_player() == Player.O
        else:  # Even numbered move (2nd, 4th, 6th, 8th) - should be O's turn
            assert game.current_player() == Player.X
    
    # Play 9th move - should result in X win
    game.move(7, 7)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    # Start with a demo game
    original_game = run_demo()
    assert original_game.status() == Status.X_WON
    assert len(original_game.history()) == 9

    # Reset the game
    new_game = CaroGame(first_player=Player.X)
    new_game.reset()

    # Check reset properties
    assert new_game.status() == Status.IN_PROGRESS
    assert new_game.winner() is None
    assert len(new_game.history()) == 0
    assert new_game.current_player() == Player.X
    assert new_game.board() == [[None] * 15 for _ in range(15)]
    assert new_game._first_player == Player.X