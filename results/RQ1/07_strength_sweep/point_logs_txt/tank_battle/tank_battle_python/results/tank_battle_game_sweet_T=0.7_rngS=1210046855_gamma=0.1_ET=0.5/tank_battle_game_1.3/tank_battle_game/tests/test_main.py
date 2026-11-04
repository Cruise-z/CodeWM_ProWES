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
    and that basic state operations work as expected.
    """
    # Create a state manager
    state = State()
    
    # Verify that the state has been initialized correctly
    game_data = state.game_data
    assert isinstance(game_data, dict)
    assert "score" in game_data
    assert "round" in game_data
    assert "game_over" in game_data
    assert "winner" in game_data
    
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


def test_core_rule_tank_functionality():
    """
    Test one small core rule: tank functionality works correctly.
    
    This test verifies that the tank can be instantiated and has the expected properties.
    """
    # Create a tank with default values
    tank = Tank()
    
    # Verify initial properties
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0
    
    # Create a tank with custom values
    tank_custom = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify custom properties
    assert tank_custom.position == (10.0, 20.0)
    assert tank_custom.direction == 45.0


def test_core_rule_projectile_functionality():
    """
    Test one small core rule: projectile functionality works correctly.
    
    This test verifies that the projectile can be instantiated and has the expected properties.
    """
    # Create a projectile with default values
    projectile = Projectile()
    
    # Verify initial properties
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (0.0, 0.0)
    
    # Create a projectile with custom values
    projectile_custom = Projectile(
        position=(15.0, 25.0),
        velocity=(5.0, 10.0)
    )
    
    # Verify custom properties
    assert projectile_custom.position == (15.0, 25.0)
    assert projectile_custom.velocity == (5.0, 10.0)