"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and ends with X_WON."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Complete the canonical nine-move sequence to end the game
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should result in win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game has ended
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # State should remain unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Still O's turn before the win
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied position
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify the game is still in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only one successful move


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Test first eight moves don't produce a win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify each move doesn't cause a win
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Ninth move should result in win for X
    game.move(7, 2)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    moves = [
        (7, 6),
        (7, 7),
        (7, 5),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game._first_player == Player.X  # Internal attribute check
    
    # Test that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None