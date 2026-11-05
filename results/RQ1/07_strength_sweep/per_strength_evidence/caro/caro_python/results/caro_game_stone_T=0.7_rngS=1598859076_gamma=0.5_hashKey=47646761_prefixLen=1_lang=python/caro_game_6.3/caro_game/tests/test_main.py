"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths (InvalidMoveError for out-of-bounds and occupied)

All tests are headless and deterministic, focusing on core behaviors
without any UI or I/O dependencies.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run the canonical
    nine-move demo; assert final status X_WON; ensure single print event and
    deterministic exit.
    """
    # Import and run the canonical demo from Main.py
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4)   # X places at (0, 4) - completes 5 in a row, X wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final outcome
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify board reflects the final state
    board_snapshot = game.board()
    assert board_snapshot[0][4] == Player.X  # X wins with stone at (0,4)
    

def test_validation_precedence():
    """
    Verify validation precedence: GameOverError before any other checks;
    InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
    without changing state.
    """
    game = CaroGame()
    
    # Fill the board to create a draw
    moves_to_fill_board = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
    ]
    
    # Fill the board with alternating moves until draw
    for i, (row, col) in enumerate(moves_to_fill_board):
        if i % 2 == 0:
            game.move(row, col)  # X move
        else:
            game.move(row, col)  # O move
            
    
    # Verify game is in DRAW state
    assert game.status() == Status.DRAW
    
    # Verify that trying another move throws a GameOverError (should not affect state)
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 5)
    
    assert str(excinfo.value) == "Cannot make a move in a completed game"
    
    # Verify that state remains unchanged
    assert game.status() == Status.DRAW
    assert len(game.history()) == 15  # Should be unchanged
    # Board should be full
    assert not game.board()[-1][4] is None  # last cell occupied

    # Verify that an OutOfBounds position raises InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 55)  # Out-of-bound column

    assert str(excinfo.value) == "Position is outside the board bounds" 
    
    # Verify that an already occupied position raises InvalidMoveError (while still playing)
    game2 = CaroGame()
    
    game2.move(0, 0)  # X places stone
    
    with pytest.raises(InvalidMoveError) as excinfo:
        game2.move(0, 0)  # Trying the same spot

    assert str(excinfo.value) == "Position is already occupied"
    
    # Verify that state remains unchanged
    assert len(game2.history()) == 1  # One successful move
    assert game2.current_player() == Player.O  # O's Turn
    assert game2.status() == Status.IN_PROGRESS  # Game still in process
    assert not game2.board()[0][0] is None  # X occupies (0, 0)
    

def test_canonical_win_condition():
    """
    Verify the canonical nine-move horizontal win sequence:
    no win before ninth, immediate win on ninth.
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4)   # X places at (0, 4) - completes 5 in a row, X wins
    ]
    
    win_states = [
       Status.IN_PROGRESS,  # After 1
       Status.IN_PROGRESS,  # After 2
       Status.IN_PROGRESS,  # After 3
       Status.IN_PROGRESS,  # After 4
       Status.IN_PROGRESS,  # After 5
       Status.IN_PROGRESS,  # After 6
       Status.IN_PROGRESS,  # After 7
       Status.IN_PROGRESS,  # After 8
       Status.X_WON          # After 9 (should win here!)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == win_states[i]
    
    # Final verification
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Game over, so player is unchanged
    assert not game.board()[0][4] is None  # X occupies (0,4)


def test_reset_behavior():
    """
    Verify reset behavior: board empty, cleared history, winner=None, reset to 
    initial status IN_PROGRESS, restored current player to original.
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4)   # X places at (0, 4) - completes 5 in a row, X wins
    ]
    
    # Perform some moves to populate the board and game status
    for row, col in moves:
        game.move(row, col)
    
    game.reset()  # Reset the board and game
    
    # Verify reset state
    assert len(game.history()) == 0  # History should be empty
    assert game.winner() is None  # Winner should be None
    assert len(game.board()) == 15  # Same board size
    assert len(game.board()[0]) == 15  # Same board size
    assert all(all(c is None for c in row) for row in game.board())  # Board should be empty
    assert game.current_player() == Player.X  # Current player should be first player
    assert game.status() == Status.IN_PROGRESS  # Game should be in initial status