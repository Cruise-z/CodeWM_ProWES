"""Test cases for the Caro game main runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since the game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and win it
    game = CaroGame()
    # Make moves to create a win for X
    # Horizontal win pattern: (0,0) to (0,4) 
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - win for X
    
    # At this point, status should be X_WON
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move at an out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an already occupied cell
    # First, make a move
    game.move(0, 0)
    # Then try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create game
    game = CaroGame(first_player=Player.X)
    
    # Sequentially make moves to create a horizontal line
    # X starts, so positions are (0,0), (1,0), (0,1), (1,1), (0,2), (1,2), (0,3), (1,3), (0,4)
    # These form a horizontal line for X at row 0
    
    # Make first 8 moves (no win yet)
    for i in range(8):
        row = 0 if i % 2 == 0 else 1
        col = i // 2
        game.move(row, col)
        
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move - this should result in a win for X
    # The 9th move is (0, 4)
    game.move(0, 4)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Verify history length
    assert len(game.history()) == 9
    
    # Verify history details
    expected_moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), 
        (0, 2), (1, 2), (0, 3), (1, 3), 
        (0, 4)
    ]
    actual_moves = [(move.row, move.col) for move in game.history()]
    assert actual_moves == expected_moves
    

def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play some moves to establish state
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    game.move(1, 1)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.board()[0][0] == Player.X
    assert game.board()[1][0] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.board()[0][0] is None  # Board should be empty
    
    # Verify we can play the same moves again
    game.move(0, 0)
    assert game.board()[0][0] == Player.X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS