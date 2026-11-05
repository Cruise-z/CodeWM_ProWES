"""Automated tests for the Caro game implementation.

This module contains protocol-level tests that verify:
1. Runtime wiring: Main.py imports and executes correctly
2. Core game behaviors: validation precedence, canonical win, reset behavior
3. Error handling: GameOverError and InvalidMoveError in appropriate contexts
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py constructs and runs the canonical demo correctly."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board shows the final state
    board_state = final_game.board()
    assert board_state[7][1] == Player.X  # The winning move
    assert board_state[7][5] == Player.X  # The move that started the sequence
    assert board_state[7][6] == Player.O  # The first O move


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves to end it
    game = CaroGame()
    
    # Make moves to create a win for X
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - wins here
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)
    
    # Even if the position is valid and empty, GameOverError should still be raised
    # because the game is already over
    assert game.status() == Status.X_WON  # Status unchanged
    

def test_invalid_move_errors():
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds column
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play on occupied cell
    
    # Ensure game state remains unchanged
    assert game.board()[7][7] == Player.X
    assert game.current_player() == Player.O  # Should be O's turn


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Positions: (row, col) for each move in the canonical sequence
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins here
    ]
    
    # Make moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that there's no win until the last move
        if i < 8:  # Before the ninth move
            assert game.status() == Status.IN_PROGRESS
        else:  # After the ninth move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final board should show the winning configuration
    assert game.board()[7][1] == Player.X  # The winning move
    # The previous moves should also be on the board
    assert game.board()[7][5] == Player.X  # First X move
    assert game.board()[7][6] == Player.O  # First O move


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make several moves to change the game state
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 6)  # X
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.board()[7][7] == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board()[7][7] is None  # Cell should be empty
    assert game.board()[7][8] is None  # Cell should be empty
    assert game.board()[7][6] is None  # Cell should be empty
    
    # Make one move after reset to verify normal operation
    game.move(0, 0)  # X
    assert game.board()[0][0] == Player.X
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS