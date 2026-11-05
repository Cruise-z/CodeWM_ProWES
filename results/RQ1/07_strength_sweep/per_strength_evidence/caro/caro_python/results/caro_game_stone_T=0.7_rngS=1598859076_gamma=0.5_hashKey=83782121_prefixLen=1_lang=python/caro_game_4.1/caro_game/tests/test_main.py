"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Core behaviors: validation precedence, canonical nine-move horizontal win,
  reset behavior, and error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py executes correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has X in the winning position
    board_state = final_game.board()
    # The ninth move was at (7, 8) which should result in a win
    assert board_state[7][8] == Player.X
    assert board_state[7][7] == Player.O
    assert board_state[7][6] == Player.X
    assert board_state[7][5] == Player.O
    assert board_state[7][4] == Player.X
    assert board_state[7][3] == Player.O
    assert board_state[7][2] == Player.X
    assert board_state[7][1] == Player.O
    assert board_state[7][0] == Player.X

    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9

    # Verify winner is Player X
    assert final_game.winner() == Player.X

    # Verify current player is still X (since the game is over)
    assert final_game.current_player() == Player.X


def test_validation_precedenceGameOverError():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make 9 moves to create a win for X
    # (7, 0) to (7, 8) in the horizontal sequence
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - Win!
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    # Try again with O trying to make a move
    with pytest.raises(GameOverError):
        game.move(1, 1)
        
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_InvalidMoveError_bounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0

    # Try another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0

    # Try to make a move on an empty board
    # (0, 0) is a valid move
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1
    
    # Try to make an out-of-bounds move again
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1


def test_validation_precedence_InvalidMoveError_occupied():
    """Test that InvalidMoveError is properly raised for occupied cells."""
    game = CaroGame()
    
    # Try to make a move on an already occupied cell
    # (0, 0) is a valid move
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1
    
    # Try to make a move on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1
    
    # Try to make a move on another already occupied cell
    # (0, 1) is a valid move
    game.move(0, 1)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Try to make a move on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 1)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win():
    """Test that canonical nine move horizontal win works as expected."""
    # Start fresh game
    game = CaroGame()
    
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    # The sequence ensures no win until the 9th move
    moves = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
    ]
    
    # Check game state progression
    for i, (row, col) in enumerate(moves, 1):
        # Check before each move
        if i == 1:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        elif i in [5, 7] and i < 9:
            # Check between moves - should still be in progress
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # Make the move
        game.move(row, col)
        
        # Check after each move
        if i == 1:
            pass  # Just made the first move - no win yet
        elif i == 5:
            pass  # Made 5 moves - should not win yet
        elif i == 7:
            pass  # Made 7 moves - should not win yet
        else:
            pass  # Rest should not win
            
        # Check current status after each move except last
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            pass  # Last check below
    
    # Last move (7, 8) must make X win
    # Note: even if the next move was already made, it shouldn't win unless the 
    # move at (7, 8) is actually the 9th move
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify final board contains correct pattern
    # X at positions (7,0) to (7,8) - total 9 stones
    # Check positions 0 through 8
    for col in range(9):
        assert game.board()[7][col] == (Player.X if col % 2 == 0 else Player.O)
    # Check remaining positions are None
    for row in range(15):
        for col in range(15):
            if row != 7 or col not in range(9):
                assert game.board()[row][col] is None

    # The final state should have X wins and be the last move
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game state to initial conditions."""
    # Start with demo configuration
    original_game = run_demo()
    
    # Verify demo finished in expected state
    assert original_game.status() == Status.X_WON
    assert original_game.winner() == Player.X
    
    # Reset the game
    original_game.reset()
    
    # Verify reset behavior
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # Default first player
    assert len(original_game.history()) == 0
    
    # Verify board is empty
    board_state = original_game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    # Verify we can still make moves after reset
    original_game.move(0, 0)
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O  # Next player
    assert len(original_game.history()) == 1
    assert original_game.board()[0][0] == Player.X
    
    # Try to make a move at an already occupied spot
    with pytest.raises(InvalidMoveError):
        original_game.move(0, 0)
        
    # Verify game state didn't change due to error
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O  # Still O's turn
    assert len(original_game.history()) == 1
    
    # Finish the reset game with another move
    original_game.move(1, 1)
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X  # Back to X's turn
    assert len(original_game.history()) == 2
    assert original_game.board()[0][0] == Player.X
    assert original_game.board()[1][1] == Player.O