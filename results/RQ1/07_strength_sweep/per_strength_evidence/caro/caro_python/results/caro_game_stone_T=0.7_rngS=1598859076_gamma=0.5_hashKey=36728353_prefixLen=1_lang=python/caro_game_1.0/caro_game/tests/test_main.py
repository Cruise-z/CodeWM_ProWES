"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game with X win."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation when game is over."""
    game = run_demo()  # This creates a game that ends in X win
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a valid move
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # These moves should lead to a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - this should create a horizontal win
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Now play the winning move
    game.move(7, 10)
    
    # After the 9th move, X should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the last move in history is correct
    last_move = game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method restores the game to its initial clean state."""
    # Create a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 7)
    game.move(7, 6)
    
    # Verify the game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Resetting again should work fine
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0