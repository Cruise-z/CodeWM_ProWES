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
    
    # Play until game is over
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10)  # X - should result in win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # State should remain unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn before the win


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # State should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves."""
    game = CaroGame(first_player=Player.X)
    
    # Make a valid move
    game.move(7, 6)
    
    # Attempt to make a move on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # State should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should have switched players


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first eight moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2)   # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Now make the ninth move to create a horizontal win for X
    game.move(7, 10)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the last move is recorded in history
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 10
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    original_game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
    ]
    
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify the game is in progress
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O
    assert len(original_game.history()) == 2
    
    # Reset the game
    original_game.reset()
    
    # After reset, it should be back to initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.board() == [
        [None for _ in range(15)]
        for _ in range(15)
    ]