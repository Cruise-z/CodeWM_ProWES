"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play the canonical sequence leading to X win
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), (7, 4),
        (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move on IN_PROGRESS game
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large
    
    # Make a valid move to put the game in progress
    game.move(7, 7)
    
    # Now test occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence resulting in a horizontal win for X."""
    game = CaroGame()
    
    # Sequence to create horizontal win for X on ninth move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Should result in win
    ]
    
    # Check that no win occurs before the ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # The ninth move should trigger a win
    game.move(7, 2) 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves to change the game state
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # O's turn was taken, so X's turn
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state after reset matches initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None