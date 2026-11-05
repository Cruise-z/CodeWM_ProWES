"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][6] == Player.X  # First move
    assert board_state[7][10] == Player.X  # Last move


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a won game
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to move to occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move horizontal sequence results in a win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the first 8 moves without a win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move that should result in a win
    game.move(7, 10)
    
    # Verify the game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    original_game.move(7, 6)
    original_game.move(6, 6)
    
    # Reset the game
    original_game.reset()
    
    # Verify the board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(original_game.history()) == 0
    
    # Verify winner is None
    assert original_game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Verify current player is back to first player
    assert original_game.current_player() == Player.X