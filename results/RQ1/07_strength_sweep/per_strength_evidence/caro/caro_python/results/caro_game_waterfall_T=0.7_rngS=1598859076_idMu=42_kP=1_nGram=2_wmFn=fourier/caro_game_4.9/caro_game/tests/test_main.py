"""Automated tests for the Caro game main functionality and rules.

These tests verify:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win
- Reset behavior
- Error paths
"""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Test that Main.run_demo() executes correctly and produces expected result."""
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify last move was by X (the winning player)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Verify board reflects the winning position
    board_state = final_game.board()
    expected_positions = [(7, 6), (7, 5), (7, 4), (7, 3), (7, 2)]  # X's winning sequence
    for r, c in expected_positions:
        assert board_state[r][c] == Player.X
    
    # Verify O's moves are also present
    o_positions = [(7, 7), (7, 8), (7, 9), (7, 10)]
    for r, c in o_positions:
        assert board_state[r][c] == Player.O


def test_validation_precedence():
    """Test that validation order is strict: GameOverError before any other checks."""
    game = CaroGame()
    
    # Play until game ends (with X winning on 9th move)
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), (7, 4), 
        (7, 9), (7, 3), (7, 10), (7, 2)
    ]
    for r, c in moves:
        game.move(r, c)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even trying to make a move on an occupied position should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)  # already occupied
    
    # And even an out-of-bounds move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)


def test_invalid_moves_raise_invalidmoveerror():
    """Verify InvalidMoveError is properly raised for invalid inputs."""
    game = CaroGame()
    
    # First make a legitimate move so game continues (not GameOver yet)
    game.move(7, 7)  # Valid move on empty cell
    
    # InvalidMoveError for out-of-bounds move on an in-progress game
    with pytest.raises(InvalidMoveError):
        game.move(20, 20)  # Way outside board
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative coordinates
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative coordinates
        
    # InvalidMoveError for trying to place on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell is occupied from previous move
    

def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in X winning on 9th move."""
    game = CaroGame()
    
    # Play first eight moves (no win yet)
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second  
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10),  # O eighth
    ]
    for r, c in moves:
        game.move(r, c)
        # Check that game remains in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make final move that should cause X to win
    final_row, final_col = 7, 2
    game.move(final_row, final_col)
    
    # Check that game now reports X as winner  
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check the history contains the correct moves
    hist = game.history()
    expected_moves = moves + [(final_row, final_col)]
    assert len(hist) == 9
    for i, (r, c) in enumerate(expected_moves):
        assert hist[i].row == r
        assert hist[i].col == c
        if i % 2 == 0:
            assert hist[i].player == Player.X  # X moves at even indices (0,2,4,6,8)
        else:
            assert hist[i].player == Player.O  # O moves at odd indices (1,3,5,7)
            
        
def test_reset_behavior():
    """Verify game reset brings everything to initial conditions."""
    # Run the demo once to get non-initial state
    final_game = run_demo()
    
    # Reset it
    final_game.reset()
    
    # Check board empty  
    board_state = final_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Check history cleared    
    assert len(final_game.history()) == 0
    
    # Check game restarts as in_progress
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check winner reset
    assert final_game.winner() is None
    
    # Check player rotation reset
    # Default first player is always X in CaroGame
    assert final_game.current_player() == Player.X
    
    # Check that we can now start making new moves
    final_game.move(7, 7)  # Make valid first move on empty board
    
    # Check this move is recorded
    hist = final_game.history()  
    assert len(hist) == 1
    assert hist[0].row == 7 and hist[0].col == 7 and hist[0].player == Player.X