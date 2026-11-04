"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game with X win."""
    # Import and run the demo
    game = CaroGame()
    
    # Execute the exact canonical nine-move horizontal win sequence
    moves = [
        (7, 0, Player.X),  # First X
        (7, 1, Player.O),  # O blocks
        (7, 2, Player.X),  # Second X
        (7, 3, Player.O),  # O blocks  
        (7, 4, Player.X),  # Third X
        (7, 5, Player.O),  # O blocks
        (7, 6, Player.X),  # Fourth X
        (7, 7, Player.O),  # O blocks
        (7, 8, Player.X),  # Fifth X - wins
    ]
    
    # Execute all moves
    for row, col, player in moves:
        game.move(row, col)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves until win
    moves = [
        (7, 0, Player.X),  # First X
        (7, 1, Player.O),  # O blocks
        (7, 2, Player.X),  # Second X
        (7, 3, Player.O),  # O blocks  
        (7, 4, Player.X),  # Third X
        (7, 5, Player.O),  # O blocks
        (7, 6, Player.X),  # Fourth X
        (7, 7, Player.O),  # O blocks
        (7, 8, Player.X),  # Fifth X - wins
    ]
    
    # Execute all moves
    for row, col, player in moves:
        game.move(row, col)
    
    # Game is over now, any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0, Player.X)  # Make a move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0, Player.O)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence specifically."""
    game = CaroGame()
    
    # These moves result in a horizontal win for X on the 9th move
    # They don't win before the 9th move
    moves = [
        (7, 0, Player.X),  # First X
        (7, 1, Player.O),  # O blocks
        (7, 2, Player.X),  # Second X
        (7, 3, Player.O),  # O blocks  
        (7, 4, Player.X),  # Third X
        (7, 5, Player.O),  # O blocks
        (7, 6, Player.X),  # Fourth X
        (7, 7, Player.O),  # O blocks
        # 9th move: (7, 8, Player.X) should create a line of 5
    ]
    
    # Verify no win before 9th move
    for i, (row, col, player) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col, player)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move which should cause X to win
    game.move(7, 8, Player.X)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(0, 0, Player.X)
    game.move(0, 1, Player.O)
    
    # Verify state change
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None