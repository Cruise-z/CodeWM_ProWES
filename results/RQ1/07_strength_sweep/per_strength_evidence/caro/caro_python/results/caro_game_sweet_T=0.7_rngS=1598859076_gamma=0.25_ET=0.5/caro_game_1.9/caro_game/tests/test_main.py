"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Even if the move is valid, it should still raise GameOverError
    # Create a new game for this test
    game2 = CaroGame()
    # Make a few moves to get into progress state
    game2.move(7, 6)
    game2.move(7, 5)
    # Now finish the game
    game2.move(7, 7)
    game2.move(7, 4)
    game2.move(7, 8)
    game2.move(7, 3)
    game2.move(7, 9)
    game2.move(7, 2)
    game2.move(7, 10)  # This should cause X to win

    # Game should now be over
    assert game2.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game2.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
        
    # Test occupied cell
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves, should not result in win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move, should result in win for X
    game.move(7, 10)  # X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None