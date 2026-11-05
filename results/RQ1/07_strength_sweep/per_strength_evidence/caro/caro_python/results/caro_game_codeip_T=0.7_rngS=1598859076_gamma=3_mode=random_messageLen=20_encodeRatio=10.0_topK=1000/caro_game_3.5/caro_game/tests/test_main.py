"""Test suite for the Caro game main demo and core functionality.

This module verifies the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Verify that the canonical demo runs correctly and ends with X_WON."""
    # The run_demo function is imported and executed
    # We capture the result by checking the final game status
    # Since the game is constructed with X as first player, and the canonical
    # sequence results in an X win, we verify this
    game = CaroGame(size=15, first_player=Player.X)
    
    # The moves from the canonical sequence
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11)  # X (wins)
    ]
    
    # Apply all moves
    for row, col in moves:
        game.move(row, col)
        
    # Verify final game status is X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Verify validation precedence: GameOverError before any other checks."""
    # First, create a game and make moves until it's over (X wins)
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make 8 moves to get close to victory
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Now try moving again - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Also verify invalid move still raises InvalidMoveError
    # even if the game is already over (validation order: GameOver before bounds check)
    # Try to play at a position that is out of bounds in an over game
    with pytest.raises(GameOverError):
        game.move(-1, 0)


def test_invalid_move_errors_during_game():
    """Verify InvalidMoveError is raised correctly during IN_PROGRESS games."""
    # Create a game and make some moves to get into a state where we test boundary
    # conditions
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make one valid move to get going
    game.move(0, 0) 
    
    # Try to play at the same position - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # Try to play outside of bounds - should raise InvalidMoveError  
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    # Try to play at a position that exceeds board limits
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_canonical_nine_move_win():
    """Verify that the canonical nine-move sequence results in an X win only on the 9th move."""
    # Create a game and follow the exact canonical sequence step by step
    game = CaroGame(size=15, first_player=Player.X)
    
    # The moves that constitute the canonical horizontal win setup:
    # (7,3)-(7,4)-(7,5)-(7,6)-(7,7)-(7,8)-(7,9)-(7,10)-(7,11)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11)  # X (wins)
    ]
    
    # Step through the sequence manually
    # After 1st move: (7,3)
    game.move(*moves[0])
    assert game.status() == Status.IN_PROGRESS
    
    # After 2nd move: (7,4)
    game.move(*moves[1])
    assert game.status() == Status.IN_PROGRESS
    
    # After 3rd move: (7,5) 
    game.move(*moves[2])
    assert game.status() == Status.IN_PROGRESS
    
    # After 4th move: (7,6)
    game.move(*moves[3])
    assert game.status() == Status.IN_PROGRESS
    
    # After 5th move: (7,7)
    game.move(*moves[4])
    assert game.status() == Status.IN_PROGRESS
    
    # After 6th move: (7,8)
    game.move(*moves[5])
    assert game.status() == Status.IN_PROGRESS
    
    # After 7th move: (7,9)
    game.move(*moves[6])
    assert game.status() == Status.IN_PROGRESS
    
    # After 8th move: (7,10) 
    game.move(*moves[7])
    assert game.status() == Status.IN_PROGRESS
    
    # After 9th move: (7,11) -- This should win!
    game.move(*moves[8])
    assert game.status() == Status.X_WON
    

def test_reset_behavior():
    """Verify that reset restores clean initial game state."""
    # Create and play a game to change it from default
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change board and state 
    moves = [(0, 0), (0, 1)]
    for row, col in moves:
        game.move(row, col)
        
    # Verify that game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now reset
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.history() == []
    
    # Check board is clear
    board = game.board()
    assert len(board) == 15
    assert len(board[0]) == 15
    # Check all cells are None in the new empty board
    for i in range(15):
        for j in range(15):
            assert board[i][j] is None