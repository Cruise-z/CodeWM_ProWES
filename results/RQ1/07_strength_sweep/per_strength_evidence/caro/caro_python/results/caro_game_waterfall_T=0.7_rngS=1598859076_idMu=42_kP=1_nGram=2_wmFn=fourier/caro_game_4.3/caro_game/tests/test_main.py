"""Automated tests for the Caro game main functionality and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Verify runtime wiring: import and execution of canonical nine-move demo."""
    final_game = run_demo()
    
    # Check final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Check the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Check the last move was indeed made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2

def test_validation_precedence() -> None:
    """Verify validation precedence: GameOverError before other validations."""
    game = CaroGame()
    
    # Make moves to get close to a win
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    
    # Now X is about to win with move (7, 2)
    # Make move that should cause X_WIN status
    game.move(7, 2)  # X - causes win
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Trying to make another move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)  # Attempting to move after game end
        
    # Even if the attempted move is out of bounds, GameOverError still raised first
    with pytest.raises(GameOverError):
        game.move(20, 20)  # Invalid coordinates but game already ended

def test_invalid_moves_during_progress() -> None:
    """Verify InvalidMoveError for out-of-bounds and occupied moves while IN_PROGRESS."""
    game = CaroGame()
    
    # Trying to make move outside board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)  # Row out bound
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)  # Column out bound
    
    # Make valid first move  
    game.move(7, 7)  # X
    
    # Trying to place on an occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell again
        
    # Check the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1

def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move horizontal win sequence."""
    # Set up game to reproduce exact canonical nine-move sequence   
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),  # X places first stone
        (7, 7),  # O places second stone
        (7, 5),  # X places third stone
        (7, 8),  # O places fourth stone
        (7, 4),  # X places fifth stone
        (7, 9),  # O places sixth stone
        (7, 3),  # X places seventh stone
        (7, 10),  # O places eighth stone
        (7, 2),  # X places ninth stone - horizontal win
    ]
    
    # Make moves one by one and verify no win happens until the 9th
    for i, (r, c) in enumerate(moves[:8]):
        game.move(r, c)
        if i < 7:   # All except the 8th
            # Check still in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Make final 9th move which triggers a win
    game.move(*moves[8])
    
    # Check final result
    assert game.status() == Status.X_WON  
    assert game.winner() == Player.X
    
    # Check the history has exactly nine entries
    hist = game.history() 
    assert len(hist) == 9
    
    # Check correct players made the correct moves
    players = [m.player for m in hist]
    expected_players = [Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X]
    assert players == expected_players

def test_reset_behavior() -> None:
    """Verify reset behavior: empty board, cleared history/winner, etc."""
    # Run the demo to get a game at its end state
    final_game = run_demo()
    
    # Reset it 
    final_game.reset()
    
    # Check board is clear
    board_state = final_game.board() 
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Check history cleared
    assert len(final_game.history()) == 0
    
    # Check winner reset
    assert final_game.winner() is None
    
    # Check status back to IN_PROGRESS
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check current player returned to first player (X)
    assert final_game.current_player() == Player.X
    
    # Check the underlying board was recreated properly (size preserved)
    board = final_game.board()
    assert len(board) == 15
    assert all(len(row) == 15 for row in board)