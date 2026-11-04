"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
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


def test_invalid_move_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the first 8 moves without a win
    moves = [
        (7, 4), (8, 4), (7, 5), (8, 5),
        (7, 6), (8, 6), (7, 7), (8, 7)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the ninth move that causes win
    game.move(7, 8)
    
    # Check final game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 7)
    game.move(8, 8)
    
    # Reset the game
    game.reset()
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check history is cleared
    assert len(game.history()) == 0
    
    # Check status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check winner is None
    assert game.winner() is None
    
    # Check current player is first player
    assert game.current_player() == Player.X