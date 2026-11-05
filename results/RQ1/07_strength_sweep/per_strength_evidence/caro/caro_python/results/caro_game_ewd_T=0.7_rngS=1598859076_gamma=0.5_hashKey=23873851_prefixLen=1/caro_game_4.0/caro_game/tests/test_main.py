"""Automated tests verifying the Caro game implementation and runtime demo.

Tests cover:
- Runtime wiring: Main.py imports and executes correctly
- Core behaviors: canonical win, validation precedence, reset behavior
- Error paths: GameOverError and InvalidMoveError usage
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to win
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), (7, 6), (7, 0), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is finished
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move on occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Verify state unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, verify no win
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
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
        # After odd moves (X's turns), X should be current player
        # After even moves (O's turns), O should be current player
        expected_player = Player.X if (i + 1) % 2 == 1 else Player.O
        assert game.current_player() == expected_player
    
    # Play 9th move (X wins)
    game.move(7, 8)  # X wins
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset() properly restores initial clean game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 7)  # X
    game.move(7, 6)  # O
    
    # Verify state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]