"""Automated tests for the Caro game main demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 1


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - This should cause X to win
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to reoccupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    # Create a fresh game
    game = CaroGame()
    
    # Sequence that leads to X winning horizontally
    moves = [
        (7, 5),  # X plays at (7,5)
        (7, 6),  # O plays at (7,6)
        (7, 4),  # X plays at (7,4)
        (7, 7),  # O plays at (7,7)
        (7, 3),  # X plays at (7,3)
        (7, 8),  # O plays at (7,8)
        (7, 2),  # X plays at (7,2)
        (7, 9),  # O plays at (7,9)
        (7, 1),  # X plays at (7,1) - Should create 5-in-a-row for X
    ]
    
    # Check status before each move
    assert game.status() == Status.IN_PROGRESS
    
    # Make each move and verify game state
    for i, (row, col) in enumerate(moves):
        # Check status before move
        if i == 8:  # After 8 moves, expect IN_PROGRESS
            assert game.status() == Status.IN_PROGRESS
        elif i == 8:  # After 9 moves, expect X_WON
            assert game.status() == Status.X_WON
        
        # Make the move
        game.move(row, col)
        
        # Check if the game has ended after this move
        if i == 8:  # The ninth move should result in win
            assert game.status() == Status.X_WON
            break
        else:
            # Game should still be in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Verify that exactly 9 moves have been recorded
    assert len(game.history()) == 9
    
    # Verify that game is actually won by X
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset properly clears the board and resets game state."""
    # Create and play a game
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify the board is empty
    board_state = game.board()
    assert all(all(cell is None for cell in row) for row in board_state)
    
    # Verify that the current player is back to the first player
    assert game.current_player() == Player.X