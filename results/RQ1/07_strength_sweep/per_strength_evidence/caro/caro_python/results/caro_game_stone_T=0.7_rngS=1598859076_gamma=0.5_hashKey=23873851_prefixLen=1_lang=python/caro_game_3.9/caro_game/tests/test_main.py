"""Automated tests for the Caro game implementation."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    assert final_game.current_player() == Player.O  # Next player should be O, but game ended


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to end the game
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
        (7, 2),  # O
        (6, 3),  # X
        (7, 3),  # O
        (6, 4),  # X
        (7, 4),  # O
        (6, 5),  # X - wins
    ]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should not have changed
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell
    
    assert len(game.history()) == 1  # History should only contain one move


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win occurs exactly on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should be in progress
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
        (7, 2),  # O
        (6, 3),  # X
        (7, 3),  # O
        (6, 4),  # X
        (7, 4),  # O
    ]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check game is still in progress for first 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play 9th move, should result in X win
    game.move(6, 5)  # X - wins
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
    ]
    for row, col in moves:
        game.move(row, col)
        
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset game
    game.reset()
    
    # Check state is restored to initial
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board