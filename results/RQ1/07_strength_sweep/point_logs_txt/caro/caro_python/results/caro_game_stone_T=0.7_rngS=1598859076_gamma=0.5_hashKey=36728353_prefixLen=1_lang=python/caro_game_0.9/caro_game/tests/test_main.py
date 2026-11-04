"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = game.board()
    # Check that the winning line (7,3) through (7,11) is all X
    for col in range(3, 12):
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()
    
    # Try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game and make a few moves to put it in progress
    new_game = CaroGame()
    new_game.move(7, 7)  # X plays
    new_game.move(7, 8)  # O plays
    
    # Try to play out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    # Try to play on an occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test that no win occurs before the ninth move
    game = CaroGame()
    
    # First 8 moves - no win
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, status should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move - should result in win for X
    game.move(7, 11)  # X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Run the demo to get a finished game
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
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
    
    # Verify current player is the first player (X)
    assert game.current_player() == Player.X