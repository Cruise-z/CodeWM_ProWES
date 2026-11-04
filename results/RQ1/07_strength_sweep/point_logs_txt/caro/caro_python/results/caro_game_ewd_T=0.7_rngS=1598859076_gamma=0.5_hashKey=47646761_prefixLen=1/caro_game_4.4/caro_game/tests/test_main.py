"""
Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths for InvalidMoveError and GameOverError
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() works correctly and produces expected outcome."""
    game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the current player is still X (should not have changed after win)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make a move to reach IN_PROGRESS status
    game.move(7, 7)
    
    # Game should be IN_PROGRESS now
    assert game.status() == Status.IN_PROGRESS
    
    # Making another move is valid
    game.move(7, 6)
    
    # After the win, game status changes to X_WON
    game.move(7, 5)
    
    # Verify game has ended
    assert game.status() == Status.X_WON
    
    # Trying to make a move after game ends should raise GameOverError,
    # even if move is otherwise valid (within bounds and empty)
    with pytest.raises(GameOverError):
        game.move(7, 4)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Trying to make a move outside the board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Occupy a cell with X
    game.move(7, 7)
    
    # Trying to make a move at the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Occupy it again as O
    game.move(7, 6)
    
    # Trying to make a move at the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win for X."""
    game = CaroGame()
    
    # Sequence of moves that result in a horizontal win for X on the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move makes the five-in-a-row for X
    ]
    
    # Verify game starts IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Apply the moves one by one 
    for i, (row, col) in enumerate(moves):
        # Verify game isn't finished before 9th move
        if i < 8:
            # Not yet a win condition
            game.move(row, col)
            # Game should still be IN_PROGRESS until 9th move  
            if i < 7:
                assert game.status() == Status.IN_PROGRESS
            # After 8th move still no win
            if i == 7:
                assert game.status() == Status.IN_PROGRESS
        else:
            # This should be the 9th move that creates five-in-a-row
            game.move(row, col)
    
    # Verify the final win condition
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset behaves correctly by restoring clean state."""
    game = CaroGame()
    
    # Start with the canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move makes the five-in-a-row for X
    ]
    
    # Apply the moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final state 
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Verify reset restored clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)]  # Clear board


def test_game_over_error_after_win():
    """Test that GameOverError is consistently raised after game completion.""" 
    game = CaroGame()
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move makes the five-in-a-row for X
    ]
    
    # Apply the win sequence
    for row, col in moves:
        game.move(row, col) 

    # Verify game has finished
    assert game.status() == Status.X_WON
    
    # Verify that no subsequent moves are allowed 
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_no_win_before_ninth_move():
    """Test that no win condition exists before the ninth canonical move."""
    game = CaroGame()
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8)
        # Do NOT add the 9th move that creates win
    ]
    
    # Apply first eight moves
    for row, col in moves:
        game.move(row, col)  
    
    # Verify still no win condition
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    

def test_reset_restores_first_player():
    """Test that reset properly restores first player after game completion.""" 
    game = CaroGame(first_player=Player.O)  # Start with O playing first
        
    moves_for_o = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move makes the five-in-a-row for X (but O played last)
        # Let's say this should actually create an O win
    ]
    
    # Apply some moves such that we go from  O -> O -> ... -> O -> O -> O -> O -> O -> O -> O -> O -> O -> ... 
    # Actually, start with X, then alternate. This will be a slightly longer sequence that ends on an O win.
    moves_for_o = [
        (7, 6),     # X goes
        (6, 6),     # O goes
        (7, 7),     # X goes 
        (6, 7),     # O goes
        (7, 5),     # X goes
        (6, 5),     # O goes
        (7, 8),     # X goes
        (6, 8),     # O goes
    ]
    
    # Apply these moves to set up scenario where it's O's turn next
    current = Player.X # Let's start with X  
    for row, col in moves_for_o:
        game.move(row, col)  
    
    # At the end, it's O's turn currently, so the following will be the 9th move that ends the game with an O win
    game.move(7, 9)  # This should put O's stone, creating a horizontal win
    
    # Verify the win condition
    assert len(game.history()) == 9
    assert game.status() == Status.O_WON
    
    # Reset the board and verify state restoration 
    game.reset() 
    
    # Verify reset worked
    assert len(game.history()) == 0  
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None  
    assert game.current_player() == Player.X  # Should be reset to default first player X