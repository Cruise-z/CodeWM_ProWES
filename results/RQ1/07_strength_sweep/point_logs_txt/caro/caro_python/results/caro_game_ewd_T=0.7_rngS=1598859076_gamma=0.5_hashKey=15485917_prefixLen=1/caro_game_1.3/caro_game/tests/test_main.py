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
    
    # Verify the last move was made by Player.X at (0, 8)
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 0
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to win the game
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    game.move(2, 0)
    game.move(0, 2)
    game.move(3, 0)
    game.move(0, 3)
    game.move(4, 0)
    game.move(0, 4)  # This move should result in a win for Player.X
    
    # Verify game is now in progress
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make a valid move
    game.move(0, 0)
    
    # Attempt to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Moves 1-8: X plays horizontally across the top row
    for col in range(8):
        game.move(0, col)
        # Verify game remains in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == Player.O  # O should be next player
        
    # Move 9: X wins by completing a horizontal line of 5
    game.move(0, 8)
    
    # Verify win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset restored clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None