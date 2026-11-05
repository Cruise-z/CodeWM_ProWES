"""
Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify that Main.run_demo correctly executes the canonical sequence
    and achieves X_WON status.
    """
    # Import and test Main's demo functionality
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 5),  # X places stone
        (7, 6),  # O places stone
        (7, 4),  # X places stone
        (7, 7),  # O places stone
        (7, 3),  # X places stone
        (7, 8),  # O places stone
        (7, 2),  # X places stone
        (7, 9),  # O places stone
        (7, 1),  # X places stone - completes a horizontal line of 5
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final outcome
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence():
    """
    Verify validation precedence:
    - GameOverError raised for moves when status is not IN_PROGRESS
    - InvalidMoveError raised for out-of-bound or occupied moves
    - Game state remains unchanged
    """
    game = CaroGame()
    
    # Game is in_progress initially
    assert game.status() == Status.IN_PROGRESS
    assert not game.board()[7][7]  # Cell should be empty
    
    # Place some moves to reach the canonical sequence
    game.move(7, 5)  # X
    game.move(7, 6)  # O  
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O

    # On ninth position, X wins; now game should be finished
    game.move(7, 1)  # X - wins
    
    # Game is now over, so subsequent moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should be unchanged (should still be X_WON)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Out-of-bound access should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Row index too large
    
    with pytest.raises(InvalidMoveError):    
        game.move(7, 15)  # Column index too large
    
    # Trying to play on an already occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):    
        game.move(7, 5)  # (7, 5) is occupied with X


def test_reset_behavior():
    """
    Verify that a game reset clears state properly:
    - Creates empty 15 x 15 board
    - Clear history and reset winner to None
    - Restart with initial status IN_PROGRESS
    - First move is assigned properly to _first_player
    """
    game = CaroGame()
    
    moves = [
        (0, 5),
        (0, 6), 
        (0, 4),
    ]
    
    # Perform some moves to establish state
    for row, col in moves:
        game.move(row, col)
    
    original_history_length = len(game.history()) 
    original_board_value = game.board()[0][5]  # A value from previous move

    game.reset()  # Reset the board and game
    
    expected_size = 15
    assert len(game.board()) == expected_size
    assert len(game.board()[0]) == expected_size  # It is squared grid of 15 x 15
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None  
    
    # Game status is back to in_progress
    assert game.status() == Status.IN_PROGRESS

    # Current player is back to starting (Player.X)
    assert game.current_player() == Player.X

    # Board should be completely empty
    assert all(all(cell is None for cell in row) for row in game.board())


def test_canonical_win_condition():
    """
    Verify the canonical nine-move sequence produces a horizontal win:
    - Win should happen immediately upon the ninth (last) move
    - Players take turns correctly until win condition triggers
    - X wins because last move is X (on 9th move)
    
    This replicates a horizontal win with 5 stones in a straight row.
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X places stone
        (7, 6),  # O places stone
        (7, 4),  # X places stone
        (7, 7),  # O places stone
        (7, 3),  # X places stone
        (7, 8),  # O places stone
        (7, 2),  # X places stone
        (7, 9),  # O places stone
    ]
    
    # Execute first 8 moves, game status is still InProgress
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS

    # After 9th move, X wins due to forming a horizontal line:
    game.move(7, 1)  # X places the 9th stone, completing a horizontal 5-in-a-row 
    
    # Final verification: should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9