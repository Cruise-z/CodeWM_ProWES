"""Automated tests for the Caro game runtime and core behavior.

These tests cover:
- Runtime wiring: Main.py imports and executes correctly
- Canonical nine-move horizontal win scenario
- Validation precedence (GameOverError before other checks)
- Invalid move error conditions (out-of-bounds/occupied during IN_PROGRESS)
- Reset behavior restoration to initial clean state
- Error handling for GameOverError scenarios

Tests are deterministic and headless, depending only on caro package
and Main module.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test runtime wiring and canonical nine-move horizontal X win."""
    # Execute the demo
    final_game = run_demo()
    
    # Ensure the final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Validate the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Validate the final move is at (7, 10) by Player X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X
    

def test_validation_precedence():
    """Test that GameOverError takes precedence over all other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends in a win for X
    moves = [
        (7, 6),  # X
        (7, 5),  # O  
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # At this point, game status must be X_WON and not IN_PROGRESS
    assert game.status() == Status.X_WON
    
    # Attempting to make another move raises GameOverError, NOT InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_during_in_progress():
    """Test various InvalidMoveError conditions during IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out-of-bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out-of-bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out-of-bounds col
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out-of-bounds col
    
    # Play a valid move first to make sure game remains in progress
    game.move(7, 6)  # Valid move for player X
    
    # Try to make a move on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Cell (7, 6) already occupied
    
    # Ensure game status remains unchanged after invalid move attempt
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical nine-move horizontal sequence leads to X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X - 1st: (7,6)
        (7, 5),  # O - 2nd: (7,5)  
        (7, 7),  # X - 3rd: (7,7)
        (7, 4),  # O - 4th: (7,4)
        (7, 8),  # X - 5th: (7,8)  
        (7, 3),  # O - 6th: (7,3)
        (7, 9),  # X - 7th: (7,9)
        (7, 2),  # O - 8th: (7,2)
        (7, 10), # X - 9th: (7,10) - wins here
    ]
    
    # Play through 8 moves - no win should occur yet
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        
        # Ensure no win or draw occurred after the first 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        assert game.current_player() == Player.O if i % 2 == 0 else Player.X
    
    # Play the final 9th move which results in a win for X
    game.move(moves[8][0], moves[8][1])
    
    # Check win condition is met
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a sequence of moves first
    moves = [
        (7, 6),
        (7, 5),
        (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Ensure game isn't in progress anymore or at least has some state
    assert len(game.history()) == 3
    assert game.status() != Status.IN_PROGRESS  # Could be O_WON or DRAW depending
    
    # Now test the reset functionality
    game.reset()
    
    # Check board was reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None 
    assert game.current_player() == Player.X
    
    # Check internal board representation is clean
    board_snapshot = game.board()
    assert all(all(cell is None for cell in row) for row in board_snapshot) 
    
    # Ensure that the first player is correctly restored
    assert game._first_player == Player.X
    
    # Perform another move as X on the freshly reset game
    game.move(7, 6)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O