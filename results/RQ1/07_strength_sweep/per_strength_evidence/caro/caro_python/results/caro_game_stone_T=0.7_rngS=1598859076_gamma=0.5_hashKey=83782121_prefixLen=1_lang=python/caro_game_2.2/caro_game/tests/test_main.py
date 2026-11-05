"""Automated tests for the Caro game implementation.

This file contains protocol-level tests that verify:
1. Runtime wiring: Main.py imports and runs correctly
2. Core game behaviors: validation precedence, canonical win, reset behavior
3. Error handling: GameOverError and InvalidMoveError usage
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py runs correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board has the correct pattern
    board_state = final_game.board()
    # Check that the first row has 5 X's in a row (indices 0-4)
    for col in range(5):
        assert board_state[0][col] == Player.X
    # Check that positions 5-14 are empty
    for col in range(5, 15):
        assert board_state[0][col] is None


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until it ends
    game = CaroGame()
    # Play moves to create a win for X
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
        
    # Try to make a move outside bounds - should raise InvalidMoveError
    # (but only if game is still in progress, which it shouldn't be here)
    # However, let's verify our specific ordering works by resetting and testing
    game.reset()
    # Now play until a draw or win, then try invalid move
    # Let's make a few valid moves first
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    # Try to make invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds on row
    # Try to make invalid move (occupied)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence leads to X win on ninth move."""
    # Create new game
    game = CaroGame(first_player=Player.X)
    
    # The sequence from Main.py
    moves = [
        (0, 0),  # X move
        (1, 0),  # O move
        (0, 1),  # X move
        (1, 1),  # O move
        (0, 2),  # X move
        (1, 2),  # O move
        (0, 3),  # X move
        (1, 3),  # O move
        (0, 4),  # X move - this should create a horizontal win for X
    ]
    
    # Play moves one by one and verify state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that there is no win before the ninth move
        if i < 8:  # Before ninth move
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # Check that there is a win after ninth move
        if i == 8:  # Ninth move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() properly restores the game to initial state."""
    # Create and play a game
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Verify game state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 2
    board_state = game.board()
    assert board_state[0][0] == Player.X
    assert board_state[1][1] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_game_over_error_after_win():
    """Test that GameOverError is properly raised after a win."""
    game = CaroGame()
    
    # Play until win
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Try to make a move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves."""
    game = CaroGame()
    
    # Try to make move on occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid - already occupied
    
    # Try to make move out of bounds (row)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Try to make move out of bounds (column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    
    # Try to make move on negative indices
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row


def test_initial_state():
    """Test that a newly created game has correct initial state."""
    game = CaroGame()
    
    # Check initial status
    assert game.status() == Status.IN_PROGRESS
    
    # Check initial player
    assert game.current_player() == Player.X
    
    # Check initial winner
    assert game.winner() is None
    
    # Check initial history
    assert len(game.history()) == 0
    
    # Check initial board
    board_state = game.board()
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    for row in board_state:
        for cell in row:
            assert cell is None