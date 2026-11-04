"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify the final state is a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board shows the correct state
    board = game.board()
    assert board[7][1] == Player.X  # Last move
    assert board[7][5] == Player.X  # First move
    assert board[7][6] == Player.O  # Second move


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 4)
    game.move(7, 7)
    game.move(7, 3)
    game.move(7, 8)
    game.move(7, 2)
    game.move(7, 9)
    game.move(7, 1)  # This move should cause X to win
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even valid moves should fail after game over
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail - cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These moves should create a horizontal win for X on the ninth move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - should create a horizontal win
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Game should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the ninth move - should result in win for X
    game.move(moves[-1][0], moves[-1][1])
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Play a few moves to change the state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Verify the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Verify the board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None