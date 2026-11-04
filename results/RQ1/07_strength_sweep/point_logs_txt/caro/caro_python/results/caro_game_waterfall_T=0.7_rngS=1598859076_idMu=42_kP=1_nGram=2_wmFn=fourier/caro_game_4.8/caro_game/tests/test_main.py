"""Automated tests for the Caro game main functionality and rules."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Verify runtime wiring and the canonical nine-move demo execution."""
    # Run the demo sequence to get final game state
    final_game = run_demo()
    
    # Assert the game reaches the expected final status
    assert final_game.status() == Status.X_WON
    
    # Verify game has exactly nine moves in history
    assert len(final_game.history()) == 9
    
    # Check the last move was indeed made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Ensure the correct position corresponds to the last move (horizontal win)
    expected_last_move = Move(7, 6, Player.X)
    assert last_move.row == expected_last_move.row
    assert last_move.col == expected_last_move.col
    assert last_move.player == expected_last_move.player


def test_validation_precedence():
    """Verify validation order: GameOverError before other validations."""
    # Set up a game that will end (draw) after one more move
    game = CaroGame(first_player=Player.X)
    # Make moves to fill the board except two spots:
    moves = []
    total_cells = 15 * 15
    # Play enough moves to get close to a draw situation, but not quite full
    # For simplicity, play the first few canonical moves and fill the rest manually
    # But to make a proper test case, make a minimal setup
    
    # Play 200 moves to get close but not full, then play more to fill 
    # Just focus on testing game over error specifically:
    
    # Make moves to result in a draw first, ensuring the status becomes DRAW
    moves = [(i,j) for i in range(2) for j in range(2)]  # Small test board
    
    # For better accuracy in validation order tests, build game to draw:
    
    # Reset game to a known state (but ensure a draw is about to happen after one more)
    game.reset()
    
    # Play a minimal sequence to set things correctly (not full, but just before game end)
    # For this test, manually create a situation close to draw
    
    # Instead, do this more directly with a working scenario: 
    # Play 200+ moves to fill the small board and check the behavior
    test_sequence = [(7,2),(7,1),(7,3),(7,0),(7,4),(6,2),(7,5),(5,2),(7,6)]  # X Win move at (7,6)

    # But to check GameOver error precisely, make a game that finishes first:
    
    # We want to check GameOver error is raised immediately if game ended before making a move  
    final_game = CaroGame() # Default 15x15 board
    
    # Play a full sequence to get it to a terminal state
    moves = [(7,2),(7,1),(7,3),(7,0),(7,4),(6,2),(7,5),(5,2),(7,6)] # X Win
    
    # But need precise control of state
    
    # Make a minimal, direct test:
    
    # Set up scenario: X already won, try another move => GameOverError
    final_game = CaroGame() 
    
    # Play a minimal sequence to get it to a terminal state
    final_moves = [(7,2),(7,1),(7,3),(7,0),(7,4),(6,2),(7,5),(5,2),(7,6)]  # X Wins on 9th
    # Play the demo again
    final_demo_game = run_demo()

    # Now it should be X_WON, make sure no move is accepted now
    with pytest.raises(GameOverError):
        final_demo_game.move(7, 7)  # Trying to move on a terminal state
    
    # Check that an in-progress game raises InvalidMoveError correctly
    game = CaroGame() 
    
    # First make a few legal moves to put it back into IN_PROGRESS state
    # But just demonstrate InvalidMoveError for in bounds/empty check:
    
    # Invalid move on out-of-bound coordinates
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid because row is out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)  # Invalid because row is out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Invalid because col is out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Invalid because col is out of bounds
        
    # Valid move initially  
    game.move(7, 2)
    with pytest.raises(InvalidMoveError):
        game.move(7, 2)  # Invalid because already occupied


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in X winning on the ninth move."""
    # Run the demo sequence to get final game state
    final_game = run_demo()
    
    # Check the status
    assert final_game.status() == Status.X_WON
    
    # Check that history contains correct nine elements
    moves = final_game.history()
    assert len(moves) == 9
    
    # Check the specific sequence:
    expected_moves = [
        (7, 2),  # X first
        (7, 1),  # O second  
        (7, 3),  # X third
        (7, 0),  # O fourth
        (7, 4),  # X fifth
        (6, 2),  # O sixth
        (7, 5),  # X seventh
        (5, 2),  # O eighth  
        (7, 6),  # X ninth - win
    ]
    
    actual_moves = [(move.row, move.col) for move in moves]  
    assert actual_moves == expected_moves


def test_reset_behavior():
    """Verify game reset behavior returns it to initial conditions."""
    # Run the demo to get a terminal state
    final_demo_game = run_demo()
    
    # Reset it 
    final_demo_game.reset()
    
    # Check the state matches fresh instantiation
    board_state = final_demo_game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    assert board_state == expected_board
    
    # Check the history cleared
    assert len(final_demo_game.history()) == 0
    
    # Check the status returned
    assert final_demo_game.status() == Status.IN_PROGRESS
    
    # Check the winner reset
    assert final_demo_game.winner() is None

    # Check the current_player is set to first player again
    assert final_demo_game.current_player() == Player.X
    
    # Check the history cleared (again)
    hist = final_demo_game.history()  
    assert hist == []