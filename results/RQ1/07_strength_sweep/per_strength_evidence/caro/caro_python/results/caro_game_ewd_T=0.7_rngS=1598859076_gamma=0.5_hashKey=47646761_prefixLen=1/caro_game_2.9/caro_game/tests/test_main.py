"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a few moves to get into progress state
    game.move(0, 0)
    game.move(1, 0)
    
    # Win the game
    game.move(0, 1)
    game.move(1, 1)
    game.move(0, 2)
    game.move(1, 2)
    game.move(0, 3)
    game.move(1, 3)
    game.move(0, 4)  # This should cause X to win
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test move on occupied cell
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Execute the first eight moves without a win
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Verify we haven't won yet
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the ninth move that should result in a win
    game.move(0, 4)  # X places at (0, 4) - Creates a horizontal line of 5 X's
    
    # Verify X has won
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the board to initial state."""
    game = CaroGame()
    
    # Make a few moves
    game.move(0, 0)
    game.move(1, 0)
    
    # Verify game has moved forward
    assert game.history() != []
    assert game.board()[0][0] is not None
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Verify board is reset to empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert game.history() == []
    
    # Verify game status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is reset to first player (X)
    assert game.current_player() == Player.X
    
    # Verify winner is cleared
    assert game.winner() is None