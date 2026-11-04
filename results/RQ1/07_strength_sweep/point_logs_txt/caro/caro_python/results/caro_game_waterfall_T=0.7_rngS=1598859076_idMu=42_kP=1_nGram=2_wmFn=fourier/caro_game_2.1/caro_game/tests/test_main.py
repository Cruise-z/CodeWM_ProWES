"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a winning state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - Should win
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)
    
    # Even if the position is valid, it should still raise GameOverError
    # Make sure we don't have a bug where InvalidMoveError would be raised instead
    # (which would indicate wrong validation order)
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied positions during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (too large)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # X makes first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to occupy same spot
    
    # Verify game state unchanged after failed moves
    assert game.current_player() == Player.O  # Should still be O's turn
    assert game.status() == Status.IN_PROGRESS  # Game should still be in progress
    assert len(game.history()) == 1  # Only one move recorded


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    # Initialize the game
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves (no win yet)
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
    
    # Make first eight moves
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is still in progress after eight moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Make the ninth move that should cause X to win
    game.move(7, 2)
    
    # Verify game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset() properly restores initial game state."""
    # Create and play a game
    original_game = CaroGame(first_player=Player.X)
    
    # Make some moves to put the game into a non-initial state
    original_game.move(7, 6)  # X
    original_game.move(7, 7)  # O
    
    # Verify game is in progress
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 2
    assert original_game.current_player() == Player.O
    
    # Reset the game
    original_game.reset()
    
    # Verify game state is back to initial conditions
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # First player restored
    assert original_game.winner() is None
    assert original_game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]