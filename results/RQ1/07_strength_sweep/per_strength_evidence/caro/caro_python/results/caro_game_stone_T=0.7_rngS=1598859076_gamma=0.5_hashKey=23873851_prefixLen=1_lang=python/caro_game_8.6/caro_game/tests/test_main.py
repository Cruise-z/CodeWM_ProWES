"""Tests for the Caro game implementation, focusing on runtime wiring and core behavior.

Verifies thecanonical nine-move horizontal X win, validation precedence,
reset behavior, and error paths.
"""

import pytest

from.Main import run_demo
from .caro import (
    CaroGame,
    Move,
    Player,
    Status,
)
from .caro.errors import GameOverError, InvalidMoveError


def test_main_runtime_wiring() -> None:
    """Test runtime wiring: import and execute canonical demo."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on finished game."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    winning_sequence = [
        (7, 2),  # X first
        (8, 2),  # O
        (7, 3),  # X second
        (8, 3),  # O
        (7, 4),  # X third
        (8, 4),  # O
        (7, 5),  # X fourth
        (8, 5),  # O
        (7, 6),  # X fifth - wins
    ]
    for row, col in winning_sequence:
        game.move(row, col)
    
    assert game.status() == Status.X_WON

    # Try to play again after game is finished
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify state is unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.current_player() == Player.O


def test_validation_precedence_invalid_bound_move_error() -> None:
    """Test InvalidMoveError for out-of-bounds move while game is IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    assert game.status() == Status.IN_PROGRESS

    # Try to play out-of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    

def test_validation_precedence_invalid_occupied_move_error() -> None:
    """Test InvalidMoveError for playing on occupied cell while game is IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play a move
    game.move(5, 5)
    
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O

    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(5, 5)
    
    assert len(game.history()) == 1  # History not changed
    assert game.status() == Status.IN_PROGRESS  # Status not changed
    assert game.winner() is None  # Winner not changed
    assert game.current_player() == Player.O  # Turn not changed
    

def test_canonical_nine_move_win_on_ninth() -> None:
    """Test canonical sequence results in X win exactly at move 9."""
    winning_sequence = [
        (7, 2),  #  X first
        (8, 2),  #  O
        (7, 3),  #  X second
        (8, 3),  #  O
        (7, 4),  #  X third
        (8, 4),  #  O
        (7, 5),  #  X fourth
        (8, 5),  #  O
        (7, 6),  #  X fifth - wins
    ]
    assert len(winning_sequence) == 9

    game = CaroGame(first_player=Player.X)
    
    assert len(game.history()) == 0
    assert.game.status()` == Status.IN_PROGRESS
    assert.game.winner()` is None
    assert.game.current_player()` == Player.X
    
    move_idx = 0
    for expected_move in winning_sequence:
        move_idx += 1
        expected_move_player = (Player.X if move_idx % 2 == 1 else Player.O)
        expected_move_status = (Status.IN_PROGRESS if move_idx < 9 else Status.X_WON)
        expected_winner = (None if move_idx < 9 else Player.X)
        expected_turn = (expected_move_player if move_idx < 9 else Player.O)
        
        game.move(expected_move[0],expected_move[1])
        
        # Verify state after every step
        assert len(game.history()) == move_idx
        assert.game.status()` == expected_move_status
        assert.game.winner`() == expected_winner
        assert.game.current_player()` == expected_turn
        
        # Verify history contains correct move
        history_item = game.history()[-1]
        assert history_item.row == expected_move[0]
        assert history_item.col == expected_move[1]
        assert history_item.player == expected_move_player
    

def test_game_reset_clears_and_reinitializes_properly():
    """Test reset restores the clean game state."""
    winning_sequence = [
       ( 7, 2),  #  X first
        (8, 2),  #  O
        ( 7, 3 ), #  X second
        (8, 3 ),  #  O
        ( 7, 4 ), #  X third
        (8, 4 ),  #  O
        ( 7,  5), #  X forth
        (8,  5),  #  O
        ( 7,  6), #  X Fifth
    ]
    assert len( winning_sequence) ==  9

    expected_history = [
       ( 7, 2, Player.X),  #(row, col, Player)
        (8, 2, Player.O),  
        ( 7, 3, Player.X),
        (8, 3, Player.O),  
        ( 7,  4, Player.X),
        (8,  4, Player.O),  
        ( 7,  5, Player.X),
        (8,  5, Player.O),  
        ( 7,  6, Player.X),
    ]

    first_game = CaroGame(first_player=Player.X)
    
    assert first_game.status()` ==Status.IN_PROGRESS
    assert first_game.winner`() is None
    assert first_game.current_player()` == Player.X
    assert first_game.history() == []
    
    # Play through canonical sequence
    for r,c in winning_sequence:
        first_game.move(r,c)
    
    assert first_game.status()` ==Status.X_WON
    assert first_game.winner`() == Player.X
    assert first_game.current_player()` == Player.O
    assert len(first_game.history()) ==  9
    assert first_game.history() ==[
     ( 7, 2, Player.X),
    (8, 2, Player.O),  
   ( 7, 3, Player.X),
    (8, 3, Player.O),  
   ( 7,  4, Player.X),
    (8,  4, Player.O),  
   ( 7,  5, Player.X),
    (8,  5, Player.O),  
   ( 7,  6, Player.X),
    ]
    assert len(first_game.history()) ==  9

   
    first_game.reset() 
    
    assert first_game.status()` ==Status.IN_PROGRESS
    assert first_game.winner`() is None
    assert first_game.current_player()` == Player.X
    assert first_game.history() == []
    
    board_snapshot = first_game.board() 
    
    
   # Verify board is all None (clean state)
   for r in board_snapshot:
        for v in r:
           assert(v is None)
    
    assert len(first_game.history()) ==  0
    assert first_game.status()` ==Status.IN_PROGRESS
    assert first_game.winner`() is None
    assert first_game.current_player()` == Player.X
    
    assert len(first_game.history()) ==  0
    assert first_game.status()` ==Status.IN_PROGRESS
    assert first_game.winner`() is None
    assert first_game.current_player()` == Player.X
    
    assert len(first_game.history()) ==  0
    assert first_game.status()` ==Status.IN_PROGRESS
    assert first_game.winner`() is None
    assert first_game.current_player()` == Player.X
    
    assert len(first_game.history()) ==  0
    assert first_game.status()` ==Status.IN_PROGRESS
    assert first_game.winner`() is None
    assert first_game.current_player()` == Player.X