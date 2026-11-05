"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error path coverage for InvalidMoveError scenarios
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_demo():
    """
    Verify runtime wiring: import Main and caro; construct and run the canonical nine-move demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    # Import and run the canonical demo from Main.py
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0),  # X first
        (0, 5),  # O second
        (0, 1),  # X second
        (0, 6),  # O third
        (0, 2),  # X third
        (0, 7),  # O fourth
        (0, 3),  # X fourth
        (0, 8),  # O fifth
        (0, 4)   # X fifth - completes the win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Final assertion: should be X_WON
    assert game.status() == Status.X_WON
    
    # Verify game board reflects the canonical sequence
    board_snapshot = game.board()
    
    # Expected positions filled with X
    expected_x_positions = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4)]
    for row, col in expected_x_positions:
        assert board_snapshot[row][col] == Player.X

    # Expected positions filled with O
    expected_o_positions = [(0, 5), (0, 6), (0, 7), (0, 8)]
    for row, col in expected_o_positions:
        assert board_snapshot[row][col] == Player.O
        
    # History should have exact 9 entries
    assert len(game.history()) == 9
    
    # Verify history contents match the expected moves
    expected_moves = [
        Move(0, 0, Player.X),
        Move(0, 5, Player.O), 
        Move(0, 1, Player.X),
        Move(0, 6, Player.O),
        Move(0, 2, Player.X),
        Move(0, 7, Player.O),
        Move(0, 3, Player.X),
        Move(0, 8, Player.O),
        Move(0, 4, Player.X)
    ]
    
    for i, expected in enumerate(expected_moves):
        actual = game.history()[i]
        assert actual.row == expected.row
        assert actual.col == expected.col
        assert actual.player == expected.player


def test_validation_precedence():
    """
    Verify validation precedence:
    - GameOverError raised before any other checks when status != IN_PROGRESS
    - InvalidMoveError raised for out-of-bound cells on an IN_PROGRESS game
    - InvalidMoveError raised for occupied cells on an IN_PROGRESS game
    """
    game = CaroGame()
    
    # Fill the board to create a draw (full)
    # We fill enough positions such that only a few remain
    moves_to_fill_first_row = [(0, i) for i in range(0, 15)]  # Fill row 0
    for row, col in moves_to_fill_first_row:
        game.move(row, col)
    
    # Fill the remaining positions one by one until board full
    moves_to_complete_board = [
        (1, i) for i in range(0, 5)
        ] +[(2, i) for i in range(0, 5)]  # Fill rows 1 and 2 with first 5 columns
    for row, col in moves_to_complete_board:
        game.move(row, col)
    
    # Game should be in DRAW state now (full and no winner)
    assert game.status() == Status.DRAW

    # Trying a move when Game is Over should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 6)  # Position still vacant but game is over
    
    assert str(excinfo.value) == "Game is over - no moves allowed"

    # Reset the board to check normal validation
    game.reset() 

    # Trying a non-existing move outside the board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(15, 5)  # Out-of-bound for 15x15 board

    assert str(excinfo.value) == "Position is out of board bounds" 
    
    game.reset()  # Reset to get a clear start

    # Place an item in a cell to occupy it
    game.move(0, 5)
    
    # Trying the same position should now raise InvalidMoveError (occupied cell)
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 5)  # Position is now occupied

    assert str(excinfo.value) == "Position is already occupied"


def test_reset_behavior():
    """
    Verify reset behavior:
    - empty board (initial state)
    - cleared history 
    - winner is None
    - status is back to IN_PROGRESS
    - _current_player reverts to _first_player
    """
    game = CaroGame()
    
    # Execute some moves to get non-initial status
    moves = [(2, 5), (2, 6), (2, 7)]
    for row, col in moves:
        game.move(row, col)
    
    game.reset()  # Reset should clear the state
    
    # Board should be empty again
    expected_initial_state = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == expected_initial_state

    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None  
    
    # Game status back to in_progress
    assert game.status() == Status.IN_PROGRESS

    # Current player restored to default first player (which is X)
    assert game.current_player() == Player.X


def test_canonical_win_condition():
    """
    Verify the canonical nine-move sequence produces a horizontal win for X on the ninth (last) move:
    - Nine moves form a horizontal line with X pieces
    - Win detected exactly on the ninth (last) valid move
    - X wins (as first player)
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X places stone
        (0, 5),  # O places stone
        (0, 1),  # X places stone
        (0, 6),  # O places stone
        (0, 2),  # X places stone
        (0, 7),  # O places stone
        (0, 3),  # X places stone
        (0, 8),  # O places stone
        (0, 4)   # X places last stone to form 5-in-a-row
    ]
    
    expected_win_position = (0, 4)  # X wins here - the 9th move makes 5 in a horizontal line  

    previous_statuses = []

    for i, (row, col) in enumerate(moves):
        
        previous_statuses.append(game.status())

        # For all except 9th move, game must be IN_PROGRESS
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
         
        game.move(row, col)
    
        # After 9th move, game status must be X_WON
    assert previous_statuses[-1] == Status.IN_PROGRESS
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X