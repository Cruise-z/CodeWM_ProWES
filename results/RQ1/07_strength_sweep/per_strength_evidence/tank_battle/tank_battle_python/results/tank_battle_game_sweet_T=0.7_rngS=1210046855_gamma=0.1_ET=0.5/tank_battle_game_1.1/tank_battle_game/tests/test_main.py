"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all the core components can be imported
    and that the Game class can be instantiated and run successfully.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run without throwing exceptions
    # Note: This test doesn't actually run the full game loop,
    # but verifies that the structure is sound
    try:
        # We're not actually calling game.run() here because
        # it would enter an infinite loop in a test environment
        # Instead, we verify that the method exists and is callable
        assert callable(getattr(game, 'run'))
    except Exception as e:
        raise AssertionError(f"Game failed to initialize properly: {e}")


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection returns a boolean.
    
    This test verifies that the collision detection system works correctly
    by checking that the detect method returns a boolean value.
    """
    # Create a collision detector
    collision = Collision()
    
    # Verify that the detect method exists and returns a boolean
    result = collision.detect()
    
    # Ensure the result is a boolean
    assert isinstance(result, bool)
    
    # In this simple implementation, it should return False
    assert result is False


def test_core_rule_state_management():
    """
    Test one small core rule: state management works correctly.
    
    This test verifies that the state management system can be initialized
    and provides access to game data.
    """
    # Create a state manager
    state = State()
    
    # Verify that the state has been initialized correctly
    game_data = state.game_data
    assert isinstance(game_data, dict)
    
    # Verify that the initial game data contains expected keys
    expected_keys = ["score", "round", "game_over", "winner"]
    for key in expected_keys:
        assert key in game_data
    
    # Verify default values
    assert game_data["score"] == 0
    assert game_data["round"] == 1
    assert game_data["game_over"] is False
    assert game_data["winner"] is None
    
    # Test incrementing score
    state.increment_score(10)
    assert state.get_score() == 10
    
    # Test setting game over
    state.set_game_over("Player1")
    assert state.game_data["game_over"] is True
    assert state.game_data["winner"] == "Player1"
    
    # Test resetting state
    state.reset()
    assert state.get_score() == 0
    assert state.game_data["game_over"] is False
    assert state.game_data["winner"] is None