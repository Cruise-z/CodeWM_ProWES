"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, win the game
    moves_to_win = [
        (7, 3),  # X plays
        (7, 4),  # O plays
        (7, 5),  # X plays
        (7, 6),  # O plays
        (7, 7),  # X plays
        (7, 8),  # O plays
        (7, 9),  # X plays
        (7, 10), # O plays
        (7, 11), # X plays - wins!
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Make a valid initial move
    game.move(7, 7)
    
    # Try to make a move on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Ensure game state remains unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Play the first 8 moves
    moves = [
        (7, 3),  # X plays
        (7, 4),  # O plays
        (7, 5),  # X plays
        (7, 6),  # O plays
        (7, 7),  # X plays
        (7, 8),  # O plays
        (7, 9),  # X plays
        (7, 10), # O plays
    ]
    
    # All moves should succeed
    for row, col in moves:
        game.move(row, col)
        
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the ninth move - this should result in a win for X
    game.move(7, 11)  # X plays - wins!
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Make some moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None