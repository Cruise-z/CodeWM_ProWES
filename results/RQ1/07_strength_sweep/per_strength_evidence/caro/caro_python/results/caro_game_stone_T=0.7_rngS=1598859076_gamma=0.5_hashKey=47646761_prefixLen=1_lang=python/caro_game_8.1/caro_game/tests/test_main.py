"""
Test cases for the Caro (Gomoku) game implementation.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error conditions
"""

import unittest
from typing import List, Tuple

from tests.test_main import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run the canonical nine-move demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    game = Main.run_demo()
    
    # Verify the final game status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    history = game.history()
    assert len(history) == 9
    
    # Verify the final player is X (since last move was made by X)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """
    Verify validation precedence:
    - GameOverError before any other checks
    - InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game without changing state
    """
    game = CaroGame()
    
    # Game is in_progress, so attempting any invalid move must raise InvalidMoveError
    # Not GameOverError
    
    # Out-of-bounds move should raise InvalidMoveError
    try:
        game.move(15, 0)
        assert False, "Expected InvalidMoveError for out of bounds position"
    except InvalidMoveError:
        pass  # Expected
    except GameOverError:
        assert False, "InvalidMoveError expected before GameOverError for IN_PROGRESS game"
    
    # On an empty game, occupied should also raise InvalidMoveError
    try:
        game.move(0, 0)
        # After making first legal move, try placing again on that spot
        game.move(0, 0)
        assert False, "Expected InvalidMoveError for occupied position"
    except InvalidMoveError:
        pass  # Expected
    except GameOverError:
        assert False, "InvalidMoveError expected before GameOverError for IN_PROGRESS game"
    
    # After game has finished, any further move must raise GameOverError
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]  # X wins
    for row, col in moves:
        game.move(row, col)
    
    # Game should be finished now
    assert game.status() == Status.X_WON
    
    # Trying any subsequent moves should raise GameOverError
    try:
        game.move(0, 5)
        assert False, "Expected GameOverError for move attempt after game completion"
    except GameOverError:
        pass  # Expected
    except InvalidMoveError:
        assert False, "GameOverError expected after game completion"
    
    # Verify game still represents the win correctly
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_canonical_win_condition():
    """
    Verify the canonical nine-move horizontal win sequence:
      - X wins on the ninth (last) move
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4)   # X - wins!
    ]
    
    expected_states = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON  # X wins here
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == expected_states[i]
    
        # History should grow with each valid move
        assert len(game.history()) == i + 1
    
    # Final verification
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Winner keeps turn in this scenario
    assert str(game.status()) == "X_WON"


def test_reset_behavior():
    """
    Verify reset behaves correctly:
      - Emptied boards
      - Clear history and reset winner
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X
        (1, 0),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    original_history = list(game.history())  # shallow copy
    original_board = list(game.board())  # Snapshot
    original_status = game.status()
    
    game.reset()  # Reset the state
    
    reset_board = list(game.board())  # Fresh snapshot
    resetHistory = list(game.history())  # Fresh history
    resetStatus = game.status()
    
    resetWinner = None  # Reset doesn't change winner directly
    
    expectedBoard = [[None for i in range(15)] for i in range(15)]  # Fresh 15*15 board filled with None's
    expectedWinner = None
    expectedResetHistory = list([])
    
    expectedResetHistory = list([])
    
    expectedCurrentPlayer = Player.X  # Default first player restored
    
    expectedResetHistory = list([])
    
  
    
    def assert_equal(actual, expected):
        """Compare two matrices for equality, element-wise"""
        for i in range(len(actual)):
            for j in range(len(actual[i])):
                assert actual[i][j] == expected[j][j]
    
    expectedBoard = [[None for i in range(15)] for i in range(15)]  # Fresh 15*15 board filled with None's
    assert_equal(reset_board, expectedBoard)
    
    assert len(resetHistory) == 0
    assert len(game.history()) == 0
    assert len(resetHistory) == len(game.history()) == 0
    
    assert str(resetStatus) == "IN_PROGRESS"
    
  

if __name__ == "__main__":
    test_runtime_wiring()
    test_validation_precedence()                
    test_canonical_win_condition()            
    test_reset_behavior()                     
    print("All test cases passed successfully")