"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = game.board()
    # Check that the winning line is indeed filled with X
    for col in range(2, 7):  # Columns 2 to 6 inclusive
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X - This should win
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to make a move on an occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as cell is already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move sequence results in a horizontal win."""
    game = CaroGame()
    
    # Execute the exact canonical moves from the design
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - This creates the win
    ]
    
    # Play moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify no win until the last move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # Last move should trigger a win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Confirm the history is correct
    assert len(game.history()) == 9
    assert game.history()[8].player == Player.X
    assert game.history()[8].row == 7
    assert game.history()[8].col == 2


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change game state
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is restored to first player
    assert game.current_player() == Player.X
    
    # Verify that we can make moves again
    game.move(7, 7)  # Should succeed
    assert len(game.history()) == 1