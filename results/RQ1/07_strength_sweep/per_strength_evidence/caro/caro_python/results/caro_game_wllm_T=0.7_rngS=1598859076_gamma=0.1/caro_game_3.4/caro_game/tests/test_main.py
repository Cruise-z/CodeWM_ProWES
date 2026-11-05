"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board state reflects the final position
    board_state = final_game.board()
    assert board_state[7][1] == Player.X  # Last move by X
    assert board_state[7][5] == Player.X  # First X move
    assert board_state[7][6] == Player.O  # First O move


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a few valid moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Try to make another move - should succeed
    game.move(7, 4)  # X
    
    # Try to make a move when game is over (should fail)
    with pytest.raises(GameOverError):
        game.move(7, 7)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Make a valid move to occupy a cell
    game.move(7, 5)  # X
    
    # Try to move to the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Make first eight moves without any wins
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After eight moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should result in a win for X
    game.move(7, 1)  # X
    # Should now be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is the first player
    assert game.current_player() == Player.X
    
    # Verify the board size hasn't changed
    assert game.board()[0][0] is None  # Basic sanity check