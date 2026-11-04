"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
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
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves (no win)
    for i in range(8):
        game.move(7, i)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should result in a win
    game.move(7, 8)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create a game and make some moves
    game = CaroGame()
    game.move(0, 0)  # Make one move
    game.move(1, 1)  # Make another move
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is first player
    assert game.current_player() == Player.X
    
    # Verify board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15