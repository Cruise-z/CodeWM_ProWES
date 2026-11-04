"""Automated tests for the Caro game main module and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns terminal state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make a few moves to get into progress state
    game.move(7, 6)
    game.move(7, 5)
    
    # Win the game
    game.move(7, 7)  # This should cause X to win
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row index too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column index too large
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row index
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column index
    
    # Occupy an empty spot
    game.move(7, 6)
    
    # Trying to occupy the same spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win for X."""
    game = CaroGame()
    
    # Execute the canonical sequence
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10), # X places at (7, 10) - wins!
    ]
    
    # Verify that no one has won before the 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the 9th move that should result in a win
    game.move(7, 10)  # X wins here
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset clears game state properly."""
    game = CaroGame()
    
    # Perform a number of moves
    game.move(7, 6)
    game.move(7, 5)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is back to first player (X)
    assert game.current_player() == Player.X
    
    # Verify winner is None
    assert game.winner() is None