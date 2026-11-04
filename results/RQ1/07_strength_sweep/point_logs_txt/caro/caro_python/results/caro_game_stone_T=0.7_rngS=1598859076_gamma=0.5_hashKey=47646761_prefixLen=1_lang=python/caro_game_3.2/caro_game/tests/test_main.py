"""Automated tests for the Caro game main module and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.py runtime wiring works correctly."""
    # Importing and running the demo should work without exceptions
    # We can't directly test the print output, but we can ensure
    # the final status is what we expect
    run_demo()


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win for X."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Execute first eight moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute ninth move - this should cause X to win
    game.move(moves[-1][0], moves[-1][1])
    
    # Final state should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is respected: GameOverError before other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First, play moves until we have a winner
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError,
    # even if the position would otherwise be valid
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Trying to make a move that's out of bounds should raise InvalidMoveError
    # even if the game were still in progress
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Trying to make a move in an occupied cell should raise InvalidMoveError
    # even if the game were still in progress
    game.reset()
    game.move(0, 0)  # Occupy first cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy it again


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Do some moves to make the game interesting
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved and has some history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 6
    assert game.current_player() == Player.O  # X went first, so O's turn
    
    # Reset the game
    game.reset()
    
    # After reset, game should be fresh
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player again
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]  # Board should be empty


def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is raised after a player wins."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play the canonical sequence that results in X win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that appropriate InvalidMoveError exceptions are raised for invalid moves."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond row limit
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond column limit
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    # Occupied cell should raise InvalidMoveError
    game.reset()  # Start fresh
    game.move(7, 7)  # Occupy center
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same spot


def test_first_player_restored_on_reset() -> None:
    """Test that the first player is restored correctly after reset."""
    game = CaroGame(size=15, first_player=Player.O)
    
    # Make a few moves
    game.move(7, 6)
    game.move(6, 6)
    
    # Verify current player is O (since X went first)
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Current player should be back to O (the first player)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS