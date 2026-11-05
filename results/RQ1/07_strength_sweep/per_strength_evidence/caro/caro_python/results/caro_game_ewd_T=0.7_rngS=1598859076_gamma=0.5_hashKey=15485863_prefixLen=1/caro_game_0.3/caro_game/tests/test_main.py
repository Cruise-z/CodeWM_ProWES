"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win sequences,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves to end it
    game = CaroGame()
    
    # Make moves to create a win for X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the position is valid and empty, it should still raise GameOverError
    # Create a new game to test this
    game2 = CaroGame()
    # Make a few moves to get into IN_PROGRESS state
    game2.move(7, 6)
    game2.move(6, 6)
    # Now try to move after game is over (should still fail)
    with pytest.raises(GameOverError):
        game2.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last move
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        
        # Check that we have the right number of moves in history
        assert len(game.history()) == i + 1
    
    # Make the 9th move that should result in a win
    game.move(7, 10)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain 9 moves
    assert len(game.history()) == 9
    
    # Check that the final move in history was indeed the winning move
    final_move = game.history()[-1]
    assert final_move.row == 7
    assert final_move.col == 10
    assert final_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method restores the game to its initial state."""
    # Create a game and make some moves
    game = CaroGame()
    
    # Make several moves to change the game state
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O  # Should be O's turn after 5 moves
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should default to X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1