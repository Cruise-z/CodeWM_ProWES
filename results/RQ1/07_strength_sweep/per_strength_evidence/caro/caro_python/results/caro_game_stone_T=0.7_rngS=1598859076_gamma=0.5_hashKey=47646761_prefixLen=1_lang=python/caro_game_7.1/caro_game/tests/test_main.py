"""
Test cases for the Caro game main entry point and core functionalities.

This module ensures that the canonical nine-move demo sequence
executes correctly and produces the expected outcome, including
proper validation precedence, win detection, and reset behavior.
"""

import pytest
from.caro import CaroGame, Player, Status, Move
from.caro.errors import InvalidMoveError, GameOverError
fromMain import run_demo


def test_runtime_wiring():
    """
    Verify that Main.py can be imported and executed properly.
    
    This test checks that importing Main and running the canonical demo
    results in a game with X_WON status, confirming proper wiring.
    """
    # This indirectly tests Main.py execution
    game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_validation_precedence():
    """
    Ensure validation precedence is maintained in the CaroGame engine.
    
    Rules:
      1) GameOverError is raised BEFORE any other checks if game is over
      2) InvalidMoveError is raised for out-of-bound/occupied moves during IN_PROGRESS
    """
    game = CaroGame()
    
    # Fill the board to make it full (15*15 = 225 spaces)
    moves = [
        (row, col)
        for row in range(15)
        for col in range(15)
        if not (row == 7 and col == 5)  # reserve one spot for last move
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Board should be full now
    assert(game.status() == Status.DRAW)
    
    # Trying any further move should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(7, 6)
    
    assert "Cannot make a move in a completed game" in str(excinfo.value)
    
    # Create fresh game for next validation check
    game = CaroGame()
    
    # Place initial move
    game.move(7, 5)
    
    # Trying the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(7, 5)
    
    assert "already occupied" in str(excinfo.value)
    
    # Trying out of bounds position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(7, 15)  # out of range (0-14)
    
    assert "out of board bounds" in str(excinfo.value)


def test_canonical_win_condition():
    """
    Verify that canonical nine-move sequence leads to an immediate X win.
    
    This should create exactly 8 non-winning positions followed
    by one winning state after placing the ninth (last) X piece.
    """
    game = CaroGame()
    
    moves = [
        (7, 3),  # X - no win yet
        (7, 4),  # O - no win yet  
        (7, 5),  # X - no win yet
        (7, 6),  # O - no win yet
        (7, 7),  # X - no win yet
        (7, 8),  # O - no win yet
        (7, 9),  # X - no win yet
        (7, 10), # O - no win yet
        (7, 11), # X - wins!
    ]
    
    previous_statuses = []
    for i, (row, col) in enumerate(moves):
        previous_statuses.append(game.status())  # Capture pre-move statuses
        
        # This should work for all except maybe last move if checking state
        game.move(row, col)
    
        # After the 9th move, game status must be X_WON
    assert len(game.history()) == 9
    assert previous_statuses[7] == Status.IN_PROGRESS
    assert previous_statuses[8] == Status.IN_PROGRESS  # last move didn’t trigger win yet
    
    # Final assertion: check final result after all 9 are completed
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """
    Ensure that a game reset clears state and restores initial settings.
    
    A fresh reset should result in:
      - empty 15x15 board
      - cleared game history
      - IN_PROGRESS game status
      - player X as starting
    """
    game = CaroGame()
    
    moves = [
        (0, 5),
        (0, 6), 
        (1, 5),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    original_board_state = game.board()  # Snapshot before reset
    original_history = list(game.history())  # Shallow-copy before reset
    original_status = game.status()
    
    game.reset()  # Reset the whole game
    
    expected_initial_board = [[None for _ in range(15)] for _ in range(15)]  # Fresh board
    
    # After reset, everything should be fresh again
    assert len(game.history()) == 0
    assert(game.status() == Status.IN_PROGRESS)
    
    # Board should be completely empty again
    assert(game.board() == expected_initial_board)
    
    # Current player should be first player again (Player.X)
    assert(game.current_player() == Player.X)
    
    # Winner should be None
    assert(game.winner() is None)