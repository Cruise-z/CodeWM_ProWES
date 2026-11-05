"""
Automated tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move sequence, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes the canonical sequence and returns a game with X_WON status."""
    game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when the game is over."""
    game = run_demo()  # This ends the game with X_WON
    
    # Attempting to make a move when the game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Out-of-bounds coordinates should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds (15 is not valid for default 15x15 board)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds (15 is not valid for default 15x15 board)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make a valid move first
    game.move(7, 7)
    
    # Trying to make another move at the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence produces the expected outcome."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2  
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
        (7, 1),  # X move 5 - completes 5-in-a-row for X!
    ]
    
    # Verify the game starts IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Apply the moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify the status before the final move is still IN_PROGRESS
        if i < len(moves) - 1:  # Not the last move
            assert game.status() == Status.IN_PROGRESS
            # Verify the player alternation
            if i % 2 == 0:  # X's turn
                assert game.current_player() == Player.O
            else:  # O's turn
                assert game.current_player() == Player.X
        else:  # Final move that creates win
            # Verify win condition was triggered
            assert game.status() == Status.X_WON
            # Verify the current player is still the winner (since game ended)
            assert game.current_player() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state including board, history, winner, and status."""
    game = run_demo()  # Start with a completed game
    
    # Store original state details
    original_size = game.board()[0][0].__class__.__module__
    original_history_length = len(game.history())
    original_status = game.status()
    
    # Reset the game
    game.reset()
    
    # Verify board is now empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is cleared
    assert game.winner() is None
    
    # Verify current player is reset to first player (X)
    assert game.current_player() == Player.X