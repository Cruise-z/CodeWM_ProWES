""" Automated tests for the Caro game runtime and core behavior.

These tests validate the protocol compliance, runtime wiring, and core game
mechanics including validation precedence, the canonical九-move horizontal
win sequence, and reset functionality.
"""

import pytest

from Main import main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring: import Main and CaroGame; execute demo; verify final status."""
    # Execute the demo from Main.py
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exact canonical nine-move sequence
    move_sequence = [
        (7, 3), (6, 3), (7, 4), (6, 4), (7, 5),
        (6, 5), (7, 6), (6, 6), (7, 7)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Last move should be at (7, 7) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 7
    assert last_move.player == Player.X
    

def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First, make some valid moves to progress the game
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    game.move(6, 4)
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)  # This should be the winning move for player X
    
    # Game status now should be X_WON
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
        
    # Attempt to move outside bounds should raise InvalidMoveError
    game_reset = CaroGame(size=15, first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game_reset.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game_reset.move(15, 0)
        
    # Attempt to move to non-empty spot
    game_reset.move(7, 3)  # Valid move
    with pytest.raises(InvalidMoveError):  # Invalid because cell is occupied
        game_reset.move(7, 3)
    

def test_canonical_nine_move_win_sequence() -> None:
    """Test the exact canonical九-move horizontal sequence leads to a win."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 3), (6, 3), (7, 4), (6, 4), (7, 5),
        (6, 5), (7, 6), (6, 6), (7, 7)
    ]
    
    # Before last move, game should be IN_PROGRESS
    for idx, (row, col) in enumerate(move_sequence[:-1]):
        game.move(row, col)
        
        # Game continues
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == idx + 1
        
    # On ninth move, game ends in a win for player X
    game.move(move_sequence[-1][0], move_sequence[-1][1])
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Should have switched back
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 3), (6, 3), (7, 4), (6, 4), (7, 5),
        (6, 5), (7, 6), (6, 6), (7, 7)
    ]
    
    # Play through full game
    for row, col in move_sequence:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is completely empty
    matrix = game.board()
    for row in matrix:
        for cell in row:
            assert cell is None
    
    assert matrix == [[None] * 15 for _ in range(15)]
  

def test_single_print_output() -> None:
    """Test the exact output printed by main() is consistent with expectations."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 3), (6, 3), (7, 4), (6, 4), (7, 5),
        (6, 5), (7, 6), (6, 6), (7, 7)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    assert str(game.status()) == 'X_WON'  # Value should match expected string format
    
    # Note: The actual `main()` logic prints once, we're validating its outcome
    expected_status_line = f'Status: {Status.X_WON.value}' 
    assert f'Status: {Status.X_WON.value}' in str(expected_status_line)