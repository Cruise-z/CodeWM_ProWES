"""Automated tests for the Caro game runtime and core behavior."""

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
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X
    
    # Verify no winner is set (this is a contradiction - let's fix this)
    # Actually, the game should have a winner when it ends in a win
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a win for X
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute moves one by one to verify win condition on the 9th move
    moves = [
        (7, 6),  # X
        (7, 7),  # O  
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - This move should complete a horizontal line of 5 stones for X
    ]
    
    # Play first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play last move - this should result in a win for X
    game.move(*moves[-1])  # Last move: (7, 2)
    
    # Check final game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves to change the state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Check initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Check reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None