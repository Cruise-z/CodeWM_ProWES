"""Automated tests for the Caro game runtime and core logic."""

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


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test move on occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Same cell should now be occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Move 1-8: Set up the sequence (no win yet)
    moves = [
        (7, 7),  # Move 1
        (7, 6),  # Move 2
        (7, 8),  # Move 3
        (7, 5),  # Move 4
        (7, 9),  # Move 5
        (7, 4),  # Move 6
        (7, 10), # Move 7
        (7, 3),  # Move 8
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9: Complete the horizontal line of 5 X's
    game.move(7, 11)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Play some moves
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Reset the game
    original_game.reset()
    
    # After reset:
    # - Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # - History should be empty
    assert len(original_game.history()) == 0
    
    # - Status should be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # - Winner should be None
    assert original_game.winner() is None
    
    # - Current player should be the first player
    assert original_game.current_player() == Player.X