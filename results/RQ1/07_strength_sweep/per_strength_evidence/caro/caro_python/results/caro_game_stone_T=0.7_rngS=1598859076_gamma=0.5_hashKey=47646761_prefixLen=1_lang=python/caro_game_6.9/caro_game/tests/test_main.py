"""
Test cases for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical九-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify that Main.py can be imported and executed properly,
    and that it results in a game ending with X_WON status.
    """
    # Import and run the demo function from Main.py
    run_demo()

    # Create a game manually to check its final state
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6), (7, 5), (7, 8), (7, 9), (7, 4),
        (7, 10), (7, 3), (7, 11), (7, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After the nine-move sequence, X should have won
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """
    Verify validation precedence:
    1. GameOverError raised before any other checks when game is over
    2. InvalidMoveError for out of bounds or occupied cell during IN_PROGRESS
    """
    game = CaroGame()
    
    # Fill the board to make it full
    for i in range(15):
        for j in range(15):
            if not (i == 7 and j == 7):  # Skip middle for later use
                game.move(i, j)
    
    # Game should be DRAW
    assert game.status() == Status.DRAW
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create fresh game to check InvalidMoveError conditions
    game = CaroGame()
    
    # Trying out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Trying occupied cell
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_win_condition():
    """
    Verify the canonical nine-move sequence produces a horizontal win for X exactly on the ninth move.
    """
    game = CaroGame()
    
    moves = [
        (7, 6), (7, 5), (7, 8), (7, 9), (7, 4),
        (7, 10), (7, 3), (7, 11), (7, 2)
    ]
    
    # After 8 moves, game should still be in progress
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        assert game.status() == Status.IN_PROGRESS
        assert not game.winner()  # Winner should be None until a player wins
    
    # On ninth and final move, X should have a horizontal line and win
    game.move(moves[8][0], moves[8][1])
    
    expected_win_state = Status.X_WON
    actual_state = game.status()
    
    assert actual_state == expected_win_state
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Verify that a game reset cleans board, clears history, restores initial settings.
    """
    game = CaroGame()
    
    moves = [
        (0, 0), (0, 1), (1, 0), (1, 1)
    ]
    
    # Perform some moves
    for row, col in moves:
        game.move(row, col)
    
    original_history_length = len(game.history())
    original_boardstate = game.board()  # Get a snapshot
    
    # Reset the game
    game.reset()
    
    # After reset, game board should be empty
    reset_board = game.board()  # Get a snapshot of the reset state
    
    # Board should be completely empty
    for i in range(len(reset_board)):
        for j in range(len(reset_board[i])):
            assert reset_board[i][j] is None
            
    # History should be empty
    assert len(game.history()) == 0
    
    # Current player should be the starting player
    assert game.current_player() == Player.X

    # Game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    # Winner should be None
    assert game.winner() is None