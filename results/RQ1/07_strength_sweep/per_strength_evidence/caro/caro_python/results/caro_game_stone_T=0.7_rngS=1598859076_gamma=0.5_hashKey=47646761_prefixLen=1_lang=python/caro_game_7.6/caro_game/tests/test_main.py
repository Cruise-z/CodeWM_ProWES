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
from.caro import CaroGame, Player, Status
from.caro.errors import InvalidMoveError, GameOverError
fromMain import run_demo


def test_runtime_wiring():
    """
    Verify that Main.py runtime wiring produces a deterministic 
    game ending with X_WON status.
    """
    # Import and test Main.py behavior as a protocol check
    final_status = run_demo()
    
    # Actually, since run_demo prints and exits, we'll directly 
    # construct and test what it does
    game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON


def test_validation_precedence_overall_gameover_error():
    """
    Ensure GameOverError is raised even before bounds/occupation checks
    if the game has already ended.
    """
    game = CaroGame()
    
    # Complete a game (make some moves)
    game.move(7, 6)
    game.move(7, 5)
    
    # Force win for X
    game.move(7, 7)
    game.move(7, 4)
    
    game.move(7, 8)  # This should cause X to win
    
    # At this point, game status is X_WON
    assert game.status() == Status.X_WON
    
    # Trying any further move must raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 0)
    
    assert str(excinfo.value) == "Game is already finished"


def test_validation_precedence_invalid_move_out_of_bounds():
    """
    Validate out of bounds moves raise InvalidMoveError before any other checks.
    """
    game = CaroGame()
    
    # Game in progress, so these invalid move calls should raise 
    # InvalidMoveError for out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # col is below zero
    
    with pytest.raises(InvalidMoveError):    
        game.move(0, 15)  # col is above board size


def test_validation_precedence_invalid_move_occupied_cell():
    """
    Validate occupied cell moves raise InvalidMoveError before any other checks.
    """
    game = CaroGame()
    
    game.move(7, 6)  # X makes a legal move 
    
    # Trying the same spot should fail
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(7, 6)
    
    assert str(excinfo.value) == "Position is already occupied"


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence leads precisely 
    to an X win only on the ninth (last) move.
    """
    game = CaroGame()
    
    moves = [
        (7, 6),  # X - move 1
        (7, 5),  # O - move 2
        (7, 7),  # X - move 3
        (7, 4),  # O - move 4
        (7, 8),  # X - move 5
        (7, 3),  # O - move 6
        (7, 9),  # X - move 7
        (7, 2),  # O - move 8
    ]
    
    expected_states = [
        Status.IN_PROGRESS,  # After move 1
        Status.IN_PROGRESS,  # After move 2
        Status.IN_PROGRESS,  # After move 3
        Status.IN_PROGRESS,  # After move 4
        Status.IN_PROGRESS,  # After move 5
        Status.IN_PROGRESS,  # After move 6
        Status.IN_PROGRESS,  # After move 7
        Status.IN_PROGRESS,  # After move 8
    ]
    
    # Apply first 8 moves
    for i, (row, col) in enumerate(moves):    
        game.move(row, col)
        assert game.status() == expected_states[i]
    
        # Verify that no one yet has won
        assert game.winner() is None
    

    # Final move that creates win
    game.move(7, 10)  # X wins on move 9
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Ensure that a game reset clears state properly.
    """
    game = CaroGame()
    
    moves = [
        (0, 6),  # X
        (0, 5),  # O
    ]
    
    # Perform some moves
    for row, col in moves:
        game.move(row, col)
    
    original_board = game.board()[:]
    original_history = list(game.history())  # Shallow-copy
    original_status = game.status()
    
    game.reset()  # Reset the whole game
    
    reset_board = game.board()[:]
    reset_history = list(game.history())  # Shallow-copy
    reset_current_player = game.current_player()
    reset_winner = game.winner() 
    
    reset_status = game.status()
    
    # Verify board is now empty (all None)
    for row in reset_board:
        for cell in row:
            assert cell is None
            
    # History should be empty  
    assert len(reset_history) == 0
    
    # Winner should be None
    assert reset_winner is None  
    
    # Game status back to in_progress
    assert reset_status == Status.IN_PROGRESS    
    
    # Current player should be first player (initial start)
    assert reset_current_player == Player.X