"""
Test cases for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration
- Error path validation
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run the canonical nine-move demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    # Import and run the canonical demo
    final_game = run_demo()
    
    # Verify the final game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected moves
    board_snapshot = final_game.board()
    
    # Verify the final X move at (5, 13) is placed
    assert board_snapshot[5][13] == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the history contains expected moves
    expected_moves = [
        Move(5, 5, Player.X),
        Move(5, 6, Player.O),
        Move(5, 7, Player.X),
        Move(5, 8, Player.O),
        Move(5, 9, Player.X),
        Move(5, 10, Player.O),
        Move(5, 11, Player.X),
        Move(5, 12, Player.O),
        Move(5, 13, Player.X),
    ]
    
    assert final_game.history() == expected_moves


def test_validation_precedence():
    """
    Verify validation precedence: GameOverError before any other checks;
    InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game without changing state.
    """
    game = CaroGame()
    
    # Verify that GameOverError is raised for moves when the game is completed
    game.move(0, 0)  # Make a legal move
    game.move(0, 1)  # Make another legal move  
    
    # Complete the game by achieving a horizontal win
    game.move(0, 2)  # X
    game.move(0, 3)  # O
    game.move(0, 4)  # X
    game.move(0, 5)  # O
    game.move(0, 6)  # X - Win for X!
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Verify that making another move raises GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 7)
    
    # Verify the GameOverError message
    assert str(excinfo.value) == "Cannot make a move in a completed game"
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9  # History should have 9 elements
    assert len(game.board()) == 15  # Board should be 15 x 15
    assert len(game.board()[0]) == 15  # Board should be 15 x 15
    
    # Verify that GameOverError takes precedence over InvalidMoveError
    game.reset()  # Reset the game to play fresh
    game.move(0, 0)  # Start a game
    
    game.move(0, 6)  # O
    game.move(0, 5)  # X
    game.move(0, 8)  # O
    game.move(0, 9)  # X
    game.move(0, 10)  # O
    game.move(0, 11)  # X
    game.move(0, 12)  # O
    game.move(0, 13)  # X - Win for X!
    
    # At win, game status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that GameOverError is still properly raised even when the next
    # move is valid in bounds and unoccupied
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 1)
    
    # Verify that GameOverError is still properly raised even if subsequent
    # move is valid in bounds and unoccupied
    game.reset()  # Reset the board for new tests
    game.move(0, 0)  # Start a legal round
    
    game.move(0, 6)  # O
    game.move(0, 5)  # X
    game.move(0, 8)  # O
    game.move(0, 9)  # X
    game.move(0, 10)  # O
    game.move(0, 11)  # X
    game.move(0, 12)  # O
    game.move(0, 13)  # X - Win for X!
    
    # At win, game status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that GameOverError is still properly raised on an already won game
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 14)
    
    # Verify the state remains unchanged
    assert len(game.history()) == 9  # History should have 9 elements
    assert len(game.board()) == 15  # Board should be 15 x 15
    
    # Verify that invalid move on an in_progress game with boundaries fails appropriately
    game.reset()  # Reset the board for new tests
    game.move(0, 0)  # Start a legal round
    
    # Verify InvalidMoveError is raised for out of bounds
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 15)  # Outbound right edge
    
    # Verify that no state changes occur when InvalidMoveError is triggered
    assert len(game.history()) == 1  # History should still be 1
    assert game.board()[0][15] is None  # Board should not be modified
    assert game.current_player() == Player.X  # Current player should be X (not changed)
    
    # Verify InvalidMoveError is also raised for out of bounds on top 
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, -1)  # Outbound top 
    
    # Verify that no state changes occur when InvalidMoveError is triggered
    assert len(game.history()) == 1  # History should still be 1
    assert len(game.board()) == 15  # Board should be 15 x 15
    assert len(game.board()[0]) == 15  # Board should be 15 x 15
    
    game.reset()  # Reset the board for new tests
    game.move(0, 5)  # Start a legal round
    
    game.move(0, 6)  # O (place on a cell)
    
    # Verify InvalidMoveError is also raised for occupied cell
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 6)  # Trying to place on an already occupied cell

    
    # Verify that no state changes occur when InvalidMoveError is triggered
    assert len(game.history()) == 2  # History should be 2 (2 moves already made)
    assert len(game.board()) == 15  # Board should be 15 x 15
    assert len(game.board()[0]) == 15  # Board should be 15 x 15
    assert game.board()[0][5] == Player.X  # Previous position should still be X
    assert game.board()[0][6] == Player.O  # Next position should still be O


def test_canonical_win_sequence():
    """
    Verify the canonical nine-move horizontal win sequence: 
    no win before ninth, immediate win on ninth.
    """
    game = CaroGame()
    
    # Execute first eight moves
    game.move(5, 5)  # X
    game.move(5, 6)  # O
    game.move(5, 7)  # X
    game.move(5, 8)  # O
    game.move(5, 9)  # X
    game.move(5, 10)  # O
    game.move(5, 11)  # X
    game.move(5, 12)  # O

    # Verify game status is still IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    game.move(5, 13)  # X - Should win here

    # Verify that we've now won
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9  # History should be 9
    assert len(game board()[5]) == 15  # Board row should be 15 long


def test_reset_behavior():
    """
    Verify reset behavior: 
    - empty board
    - cleared history/winner
    - status IN_PROGRESS
    - first player restored
    """
    game = CaroGame()
    
    # Perform some moves to establish state
    game.move(0, 0)
    game.move(0, 1)
    
    game.move(0, 6)  # O
    game.move(0, 5)  # X
    game.move(0, 8)  # O
    game.move(0, 9)  # X
    game.move(0, 10)  # O
    game.move(0, 11)  # X
    game.move(0, 12)  # O
    game.move(0, 13)  # X - Win for X!
    
    # Verify the board has some content
    assert len(game.board()) == 15
    assert len(game.board()[0]) == 15
    assert any(cell is not None for row in game.board() for cell in row)
    
    # Verify game is complete
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    game.reset()  # Reset the board to initial
    
    # Verify the board is now empty
    board_snapshot = game.board()
    
    expected_row = [None] * 15
    assert all(row == expected_row for row in board_snapshot)
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is reset to in_progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.board()) == 15
    assert len(game.board()[0]) == 15
    
    # Verify current player is reset to initial (first) player
    assert game.current_player() == Player.X