"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and ends in X_WIN."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_gameover_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validations on finished games."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 0),  # X plays here
        (6, 0),  # O plays here
        (7, 1),  # X plays here
        (6, 1),  # O plays here
        (7, 2),  # X plays here
        (6, 2),  # O plays here
        (7, 3),  # X plays here
        (6, 3),  # O plays here
        (7, 4),  # X plays here - this should result in X winning
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Play a valid move
    game.move(7, 0)
    
    # Try to play at the same position again - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical moves result in X win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence
    moves = [
        (7, 0),  # X plays here
        (6, 0),  # O plays here
        (7, 1),  # X plays here
        (6, 1),  # O plays here
        (7, 2),  # X plays here
        (6, 2),  # O plays here
        (7, 3),  # X plays here
        (6, 3),  # O plays here
        (7, 4),  # X plays here - this should result in X winning
    ]
    
    # Play first 8 moves, checking for no win after each
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play final move - this should result in X win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to change the state
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Save initial state
    initial_history_len = len(game.history())
    initial_status = game.status()
    initial_current_player = game.current_player()
    initial_board = game.board()
    
    # Reset the game
    game.reset()
    
    # Assert that reset brings back initial state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.board() != initial_board  # Should be different object now
    assert game.board() == [[None] * 15 for _ in range(15)]  # Should be completely empty