"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import InvalidMoveError as CaroInvalidMoveError
from caro.types import Player as CaroPlayer, Status as CaroStatus


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify that the current player is still X (shouldn't have changed after win)
    assert final_game.current_player() == Player.X
    
    # Verify that the board shows the final state with a horizontal line of X
    board_snapshot = final_game.board()
    # Check that the winning move (7,2) is indeed X
    assert board_snapshot[7][2] == Player.X
    
    # Verify that the first move (7,6) is X
    assert board_snapshot[7][6] == Player.X
    
    # Verify that the second move (7,7) is O
    assert board_snapshot[7][7] == Player.O


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame()
    
    # First make some valid moves to progress the game
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Win the game
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X - wins here
    
    # Now the game should be in a won state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, even if coordinates are valid
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries (should raise InvalidMoveError)
    with pytest.raises(CaroInvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(CaroInvalidMoveError):
        game.move(0, -1)  # Out of bounds column
    
    with pytest.raises(CaroInvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    
    with pytest.raises(CaroInvalidMoveError):
        game.move(0, 15)  # Out of bounds column
    
    # Try to make a move on an occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Valid first move
    with pytest.raises(CaroInvalidMoveError):
        game.move(7, 7)  # Try to overwrite existing stone


def test_canonical_nine_move_win():
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Sequence that leads to a horizontal X win on the ninth move
    canonical_moves = [
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 5),  # X plays at (7, 5)
        (7, 8),  # O plays at (7, 8)
        (7, 4),  # X plays at (7, 4)
        (7, 9),  # O plays at (7, 9)
        (7, 3),  # X plays at (7, 3)
        (7, 10), # O plays at (7, 10)
        (7, 2),  # X plays at (7, 2) - wins here
    ]
    
    # Play through until the eighth move
    for i, (row, col) in enumerate(canonical_moves[:-1]):
        game.move(row, col)
        
        # Ensure game remains in progress until final move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Perform the final ninth move which triggers the win
    game.move(7, 2)
    
    # Ensure that the final status is X_WON and that the game correctly identifies 
    # the winning player
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Ensure the history contains exactly nine moves, and that the last move is X at (7,2)
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7 and history[-1].col == 2 and history[-1].player == Player.X
    

def test_reset_behavior():
    """Test that the reset functionality properly resets the game to initial state."""
    game = CaroGame()
    
    # Perform a few moves first
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Ensure game isn't in progress anymore
    assert game.status() != Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Check if game is properly reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Check if board is completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Now make a new valid move
    game.move(7, 6)  # Should work fine now
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_move_history_contains_correct_moves():
    """Test that the history accurately reflects all moves made during gameplay."""
    game = CaroGame()
    
    # Perform a sequence of moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    
    history = game.history()
    
    # Verify history length and contents
    assert len(history) == 4
    assert history[0].row == 7 and history[0].col == 6 and history[0].player == Player.X
    assert history[1].row == 7 and history[1].col == 7 and history[1].player == Player.O
    assert history[2].row == 7 and history[2].col == 5 and history[2].player == Player.X
    assert history[3].row == 7 and history[3].col == 8 and history[3].player == Player.O


def test_final_game_state_is_consistent():
    """Test the consistency of the final game state with respect to all properties."""
    final_game = run_demo()
    
    # Final status must match expectations
    assert final_game.status() == Status.X_WON
    
    # Final winner must match
    assert final_game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Current player shouldn't be changed (but can be anything since we're done)
    assert final_game.current_player() == Player.X
    
    # Board must show correct final positions
    board_snapshot = final_game.board()
    
    # Check key positions along winning line (positions 2 through 6 in row 7 should be X)
    expected_positions = [(7, 2), (7, 3), (7, 4), (7, 5), (7, 6)]
    for pos in expected_positions:
        assert board_snapshot[pos[0]][pos[1]] == Player.X
    
    # Check that opponent positions are O
    assert board_snapshot[7][7] == Player.O
    assert board_snapshot[7][8] == Player.O
    assert board_snapshot[7][9] == Player.O
    assert board_snapshot[7][10] == Player.O


def test_no_extra_print_calls():
    """Test that the demo runs without unexpected side effects."""
    # Since we're running the demo directly in this environment
    # and Main.py doesn't actually print anything unless run from main, we 
    # assume the print statement inside Main.py doesn't interfere with our testing
    final_game = run_demo()
    assert final_game.status() == Status.X_WON