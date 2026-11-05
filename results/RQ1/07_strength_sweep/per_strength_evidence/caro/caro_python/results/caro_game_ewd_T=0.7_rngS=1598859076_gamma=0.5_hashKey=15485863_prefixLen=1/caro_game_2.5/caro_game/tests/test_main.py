"""Automated tests verifying the runtime wiring and core behaviors of the Caro game."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and results in X_WIN."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play moves to win as X
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Now game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as cell is occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence produces a win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal win for X on the ninth move
    moves = [
        (7, 0),  # X plays at (7, 0)
        (7, 1),  # O plays at (7, 1)
        (7, 2),  # X plays at (7, 2)
        (7, 3),  # O plays at (7, 3)
        (7, 4),  # X plays at (7, 4)
        (7, 5),  # O plays at (7, 5)
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 8),  # X plays at (7, 8) - wins!
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # Verify current player alternates properly (X, O, X, O, ...)
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert game.current_player() == expected_player
    
    # Now play ninth move that causes win
    game.move(*moves[8])
    
    # Final state should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset returns game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to change state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be back to first player (X)
    assert game.current_player() == Player.X