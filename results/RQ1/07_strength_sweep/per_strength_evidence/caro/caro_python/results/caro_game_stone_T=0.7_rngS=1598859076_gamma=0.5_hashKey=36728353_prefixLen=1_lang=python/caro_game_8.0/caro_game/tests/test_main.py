"""Tests for the Caro game demo and core functionality.

These tests validate:
- Runtime wiring: import and execute the demo successfully
- Canonical win behavior: 9-move horizontal win for X
- Validation precedence: GameOverError before other checks
- Reset behavior: restores clean initial state
- Error handling: appropriate exceptions raised for bad moves
"""

import sys
from typing import List

# Test dependencies
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs and ends with correct X win status."""
    # Capture stdout
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line with correct format
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise nine-move sequence leads to an X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Execute precise nine move sequence from design
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9),  # Horizontal X sequence
        (7, 5),                          # Block O
        (7, 4), (7, 3), (7, 2), (7, 1)   # Additional X moves
    ]
    
    history: List[Move] = []
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        history.append(Move(row, col, Player.X if i % 2 == 0 else Player.O)) 
        
        # Verify status before ninth move is IN_PROGRESS
        if i < 8:
            assert game.status() == Status.IN_PROGRESS, f"Expected IN_PROGRESS before move {i+1}"

    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.history() == history


def test_validation_precedence_game_over_error() -> None:
    """Test: GameOverError is raised immediately if trying to move when game is not in progress."""
    game = CaroGame(first_player=Player.X)
    
    # Play the entire nine move sequence to end game
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9),  # Horizontal X sequence
        (7, 5),                          # Block O
        (7, 4), (7, 3), (7, 2), (7, 1)   
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Now game is finished - verify GameOverError on subsequent moves
    try:
        game.move(7, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # expected
    except Exception as e:
        assert False, f"Wrong Exception {type(e)}, Expected: GameOverError"


def test_validation_precedence_invalid_moves_bounds() -> None:
    """Test: out of bound moves raise invalidMoveError before other checks even if board is in progress."""    
    game = CaroGame(first_player=Player.X)
    
    try:
        game.move(-1, 0)  # Out of lower bounds
    except InvalidMoveError:
        pass  # expected
    except GameOverError:
        assert False, f"Incorrectly raises GameOverErr for bounds violation"    
        
    try:
        game.move(20, 0)  # Out of higher bounds
    except InvalidMoveError:
        pass  # expected
    except GameOverError:
        assert False, f"Incorrectly raises GameOverErr for bounds violation"

    try:
        game.move(7, 30)  # Out of higher bounds  
    except InvalidMoveError:
        pass  # expected
    except GameOverError:
        assert False, f"Incorrectly raises GameOverErr for bounds violation"    
        
    try:
        game.move(7, -2)  # Out of lower bounds
    except InvalidMoveError:
        pass  # expected
    except GameOverError:
        assert False, f"Incorrectly raises GameOverErr for bounds violation"

    # Game status and state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X


def test_validation_precedence_invalid_moves_occupied() -> None:
    """Test: Occupied cell move raises invalidMoveError before other checks even if board is in progress."""    
    game = CaroGame(first_player=Player.X)
    
    # First make a legitimate move
    try:
        game.move(7, 7)  # Legal move
    except BaseException:
        assert False, f"'7,7' should be legal"
    
    try:
        game.move(7, 7)  # Now try and occupy the occupied space
    except InvalidMoveError:
        pass  # expected
    except GameOverError:
        assert False, f"Incorrectly raises GameOverErr for occupied move" 

    # Game status and state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7
    assert game.current_player() == Player.O 


def test_reset_behavior() -> None:
    """Test: reset() cleans up board, history, winner, and restores initial state."""
    original_first_player = Player.O
    original_size = 9  # Smaller size for easier testing
    
    original_game = CaroGame(size=original_size, first_player=original_first_player)
    
    moves = [(1, 0), (1, 3), (1, 6)]
    
    for row, col in moves:
        original_game.move(row, col)
    
    original_board = [[cell for cell in row] for row in original_game.board()]
    original_history = [*original_game.history()]  # Create copy
    original_winner = original_game.winner()
    original_status = original_game.status() 
    original_cp = original_game.current_player()
    

    original_game.reset()  # Reset
    
    reset_game = original_game  # Same reference after reset

    reset_state = {
        'board'      : reset_game.board(),
        'history'    : reset_game.history(), 
        'winner'     : reset_game.winner(),
        'status'     : reset_game.status(),
        'cp'         : reset_game.current_player(),
        'size_known' : reset_game._board.size == 9  # internal state
    }
    
    expected_state = {
        'board'       : [[None]*original_size for _ in range(original_size)],
        'history'     : [], 
        'winner'      : None,
        'status'      : Status.IN_PROGRESS,
        'cp'          : original_first_player,
        'size_known'  : True
    }

    assert expected_state == reset_state, f"Mismatch in resets:\nExpected: {expected_state}\nActual: {reset_state}"