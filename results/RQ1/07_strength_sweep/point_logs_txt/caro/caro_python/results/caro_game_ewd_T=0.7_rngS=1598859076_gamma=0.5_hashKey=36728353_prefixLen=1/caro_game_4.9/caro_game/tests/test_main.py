"""Protocol-level pytest verifying runtime wiring and core rules for Caro game."""

import sys
from typing import Any

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import, construct, run demo, assert final state."""
    # Import and run the demo
    game = run_demo()
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify the last move in history was placed at (0, 8) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # First make some moves to get into progress status
    for i in range(3):
        game.move(0, i) 
    
    # Now game is in progress - we can make valid moves
    game.move(1, 0) 
    
    # Game ends with a win
    game.move(2, 0)  
    assert game.status() != Status.IN_PROGRESS  # Game over

    # Attempting another move after game over should raise GameOverError 
    with pytest.raises(GameOverError) as exc_info:
        game.move(3, 0)
    
    # Must be GameOverError type (specificity checked only by type)
    assert isinstance(exc_info.value, GameOverError)
    
    # Verify that game remains unchanged 
    assert game.status() == Status.X_WON
    assert len(game.history()) == 4


def test_validation_precedence_invalid_moves() -> None:
    """Test validation precedence with invalid moves in IN_PROGRESS games."""
    game = CaroGame()
    
    # Test outside board bound
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(-1, 0)  
    
    # Test occupied space
    game.move(0, 0)  # First move valid
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(0, 0)  
    
    # Game must remain unchanged 
    assert game.status() == Status.IN_PROGRESS  # Still in progress  
    assert len(game.history()) == 1  # Only first move counts 
    assert game.history()[0].player == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win on ninth move."""
    game = CaroGame()
    
    # Play 8 moves in first row (0 to 7)
    for col in range(8):
        game.move(0, col)
        # After every move except ninth, status must still be in_progress  
        if col != 7:
            assert game.status() == Status.IN_PROGRESS  
        else:
            # After the 8th move we shouldn't have won yet
            pass 

    # Play the 9th move which should result in win
    game.move(0, 8)  
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    history = game.history()
    expected_moves = [(0, i) for i in range(9)] 
    actual_moves = [(move.row, move.col) for move in history]
    assert actual_moves == expected_moves
    for move in history:
        assert move.player == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play several moves to get into interesting game state
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2)] 
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're not in initial state
    assert game.status() == Status.IN_PROGRESS  
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset game
    game.reset() 
                
    # Verify that state has returned cleanly to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 0
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None  # All are empty
    assert game._board.size == 15  # Default board size retained
    
    # Test playing again after reset - should be valid
    try:
        game.move(7, 7)
    except Exception:
        pytest.fail(f"Should be able to make a move after reset. Got {sys.exc_info()[0]}")  

    history_after = game.history()
    expected_move = Move(7, 7, Player.O)  
    assert len(history_after) == 1
    actual_move = history_after[0]
    assert actual_move.row == expected_move.row  
    assert actual_move.col == expected_move.col
    assert actual_move.player == expected_move.player

def test_import_structure() -> None:
    """Test all required imports work correctly without error."""
    from caro import CaroGame as CG, Player as P, Status as S, Move as M  
    from caro.errors import GameOverError as GOE, InvalidMoveError as IMO
    import Main
    
    # Just checking that imports don't fail
    _game = CG() 
    _p = P.X
    _s = S.IN_PROGRESS  
    _m = M(0, 0, P.X)  
    _goe = GOE("")
    _imo = IMO("")