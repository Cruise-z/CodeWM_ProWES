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
    
    # Try to make a move outside the board boundaries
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
    
    # Make first move
    game.move(7, 7)
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the moves from the canonical sequence
    moves = [
        (7, 5), (8, 5), (7, 6), (8, 6), (7, 7),
        (8, 7), (7, 8), (8, 8), (7, 9)
    ]
    
    # Play all moves except the last one
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
        
        # Verify the move was recorded
        assert len(game.history()) == i + 1
        assert game.history()[-1].row == row
        assert game.history()[-1].col == col
        assert game.history()[-1].player == Player.X if i % 2 == 0 else Player.O
    
    # Play the last move that should result in a win
    game.move(*moves[-1])
    
    # Verify that the game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the complete history
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a demo game
    original_game = run_demo()
    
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
    
    # Verify current player is back to first player (X)
    assert original_game.current_player() == Player.X