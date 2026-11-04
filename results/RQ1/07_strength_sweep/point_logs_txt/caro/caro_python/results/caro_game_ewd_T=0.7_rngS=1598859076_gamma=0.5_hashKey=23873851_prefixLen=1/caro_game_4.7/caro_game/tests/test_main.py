"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends in a win
    canonical_moves = [
        (7, 0),  # X move
        (8, 0),  # O move
        (7, 1),  # X move
        (8, 1),  # O move
        (7, 2),  # X move
        (8, 2),  # O move
        (7, 3),  # X move
        (8, 3),  # O move
        (7, 4),  # X move (winning move)
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Verify the game is now in a completed state
    assert game.status() == Status.X_WON

    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # History should remain unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)

    # Try to move out-of-bounds, should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    # Try to move at an occupied position, should raise InvalidMoveError
    game.move(0, 0)  # First move by X
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell again


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win sequence."""
    game = CaroGame(first_player=Player.X)

    # Sequence of moves that leads to horizontal X win
    canonical_moves = [
        (7, 0),  # X move
        (8, 0),  # O move
        (7, 1),  # X move
        (8, 1),  # O move
        (7, 2),  # X move
        (8, 2),  # O move
        (7, 3),  # X move
        (8, 3),  # O move
        (7, 4),  # X move (winning move)
    ]
    
    # Play moves one by one, verify no win before ninth
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except last
        game.move(row, col)
        # Should be in progress up until the last move
        assert game.status() == Status.IN_PROGRESS

    # The last move should result in a win
    game.move(*canonical_moves[-1])  # Last move (7,4) by X
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game to a clean initial state."""
    game = CaroGame(first_player=Player.X)

    # Play some moves
    canonical_moves = [
        (7, 0),  # X move
        (8, 0),  # O move
        (7, 1),  # X move
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Verify state before reset
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O

    # Perform reset
    game.reset()

    # Verify state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None]*15 for _ in range(15)]