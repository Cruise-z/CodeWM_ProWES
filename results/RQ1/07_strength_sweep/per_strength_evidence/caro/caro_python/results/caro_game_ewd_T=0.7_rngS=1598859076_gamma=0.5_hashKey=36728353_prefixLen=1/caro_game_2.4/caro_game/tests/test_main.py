"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other checks when game is finished."""
    game = run_demo()  # Creates a won game
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds move on an IN_PROGRESS game."""
    game = CaroGame()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test InvalidMoveError for occupied cell move on an IN_PROGRESS game."""
    game = CaroGame()
    game.move(7, 7)  # First move OK
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Should be O's turn


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test the sequence step by step to verify no win before ninth move
    game = CaroGame()
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins on 9th move
    ]

    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify no win after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1

    # Play the 9th move which should result in win
    game.move(7, 1)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create and play a game
    game = CaroGame()
    moves = [(7, 5), (7, 6), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None