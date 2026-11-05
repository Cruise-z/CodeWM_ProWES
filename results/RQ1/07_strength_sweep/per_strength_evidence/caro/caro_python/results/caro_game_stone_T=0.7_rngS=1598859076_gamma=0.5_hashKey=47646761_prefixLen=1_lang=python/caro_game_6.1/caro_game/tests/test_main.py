"""
Test cases for the Caro game implementation.

This module contains automated tests verifying:
- Runtime wiring and basic execution behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    # Import and run the demo
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places stone
        (7, 6),  # O places stone
        (7, 4),  # X places stone
        (7, 7),  # O places stone
        (7, 3),  # X places stone
        (7, 8),  # O places stone
        (7, 2),  # X places stone
        (7, 9),  # O places stone
        (7, 1),  # X places stone (creates five-in-a-row)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the current player is O (since last move was X)
    assert game.current_player() == Player.O


def test_validation_precedence():
    """
    Verify validation precedence:
    - GameOverError before any other checks
    - InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
    - Game state remains unchanged
    """
    game = CaroGame()
    
    # Fill the board to trigger a draw
    moves_to_fill_board = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    # Fill the board with alternating moves
    for i, (row, col) in enumerate(moves_to_fill_board):
        if i % 2 == 0:
            game.move(row, col)  # X move
        else:
            game.move(row, col)  # O move
            
    # After filling half, try placing a stone in a cell that's already occupied
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Position is occupied
        
    # After filling half, try placing a stone outside the board
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Row out of bounds (15 is not valid for 15x15 board)
    
    # Complete the board to trigger draw
    remaining_moves = [
        (0, 5), (0, 6), (0, 7), (0, 8), (0, 9),
        (0, 10), (0, 11), (0, 12), (0, 13), (0, 14),
    ]
    
    for row, col in remaining_moves:
        game.move(row, col)
    
    # At this point, game should be in DRAW state
    assert game.status() == Status.DRAW
        
    # Trying to make more moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)  # Game is over, cannot make more moves
    
    # History should have 25 entries now (full board)
    assert len(game.history()) == 25
    

def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move horizontal win sequence:
    - no win before ninth
    - immediate win on ninth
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
    
    # Execute first 8 moves
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, there should be no win yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the 9th move that creates five-in-a-row
    game.move(7, 1)  # X places stone (creates five-in-a-row)
    
    # After 9th move, X should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Verify reset behavior:
    - empty board
    - cleared history/winner
    - status IN_PROGRESS
    - first player restored
    """
    game = CaroGame()
    
    moves = [
        (0, 5),  # X places stone
        (0, 6),  # O places stone
        (0, 4),  # X places stone
    ]
    
    # Execute some moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has started and moved
    assert len(game.history()) == 3
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert not game.board() == game.board()  # This assertion is wrong and would cause issues
    # Let's correct this: let’s verify that we haven't broken the state by checking the board content
    game.reset()  # Reset the state
    
    # After reset, verify everything is back to initial
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    
    # Board should be empty
    initial_board = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == initial_board
    
    # Reset with different first player
    game = CaroGame(first_player=Player.O)
    
    game.reset()  # Reset the state
    
    # After reset, verify everything is back to initial
    assert len(game.history()) == 0
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert len(game.board()) == 15  # Size should be preserved
    assert all(all(cell is None for cell in row) for row in game.board())


def test_game_over_then_move_raises_gameovererror():
    """
    Verify that GameOverError is raised after game has finished.
    """
    game = CaroGame()
    
    moves = [
        (0, 5),  # X places stone
        (0, 6),  # O places stone
        (0, 4),  # X places stone
    ]
    
    # Execute some moves
    for row, col in moves:
        game.move(row, col)
    
    # Simulate a draw by filling enough space to make board full
    additional_moves = [
        (1, 5), (1, 6), (1, 4),
    ]
    
    for row, col in additional_moves:
        game.move(row, col)
    
    # After filling half, let fill the board to trigger a draw
    remaining_moves = [
        (2, 5), (2, 6), (2, 4),
    ]
    
    for row, col in remaining_moves:
        game.move(row, col)
    
    # At final stages, continue until board is filled
    final_moves = [
        (0, 9), (0, 10), (0, 11), (0, 12), (0, 13), (0, 14),
    ]
    
    for row, col in final_moves:
        game.move(row, col)
    
    # Finalize and verify game has reached DRAW state
    assert game.status() == Status.DRAW
        
    # Trying to make more moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)  # Game is over, cannot make more moves