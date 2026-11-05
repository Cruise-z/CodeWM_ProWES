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
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make a valid move
    game.move(7, 7)
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test that no win occurs before the ninth move
    game = CaroGame()
    
    # Make first eight moves
    canonical_moves = [
        (7, 7),  # X first
        (7, 6),  # O second
        (7, 8),  # X third
        (7, 5),  # O fourth
        (7, 9),  # X fifth
        (7, 4),  # O sixth
        (7, 10), # X seventh
        (7, 3),  # O eighth
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 11)  # X ninth - wins
    
    # Check that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Run the demo to completion
    game = run_demo()
    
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
    
    # Verify current player is first player (X)
    assert game.current_player() == Player.X