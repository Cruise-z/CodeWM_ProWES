"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create game instance
    game = Game()
    
    # Verify all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that run method can be called without error
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_returns_boolean():
    """
    Test that collision detection returns a boolean value.
    
    This validates one small core rule: collision detection must return a bool.
    """
    collision = Collision()
    
    # Call detect method and verify return type
    result = collision.detect()
    
    assert isinstance(result, bool)


def test_state_management():
    """
    Test basic state management functionality.
    
    Verifies that the state object can be created and accessed properly.
    """
    state = State()
    
    # Test initial state values
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    
    # Test setting new values
    state.set_score(100)
    state.set_round_number(5)
    state.set_game_over(True)
    
    # Verify values were updated
    assert state.get_score() == 100
    assert state.get_round_number() == 5
    assert state.is_game_over() is True