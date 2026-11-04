"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game can be run without exceptions
    try:
        # We don't actually call run() here since it would execute
        # the full game loop, but we verify the object exists and 
        # has the expected structure
        assert game is not None
        assert tank is not None
        assert projectile is not None
        assert collision is not None
        assert state is not None
        
        # Verify that the game has the expected components
        assert hasattr(game, '_tank')
        assert hasattr(game, '_projectile')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_state')
        
        # Verify that the components are of the correct types
        assert isinstance(game._tank, Tank)
        assert isinstance(game._projectile, Projectile)
        assert isinstance(game._collision, Collision)
        assert isinstance(game._state, State)
        
    except Exception as e:
        raise AssertionError(f"Runtime wiring test failed: {e}")


def test_core_rule_simple_collision_detection():
    """
    Test one small core rule: collision detection returns a boolean value.
    
    This test focuses on verifying that the collision detection logic
    returns the expected type and value for a simple case.
    """
    # Create a collision detector
    collision = Collision()
    
    # Test that detect() method exists and returns expected type
    try:
        result = collision.detect()
        
        # Verify that the result is either True, False, or None
        assert result is None or isinstance(result, bool)
        
        # In our simple implementation, we expect True
        # This validates the core rule behavior
        assert result is True
        
    except Exception as e:
        raise AssertionError(f"Core rule test failed: {e}")


def test_tank_movement_and_firing():
    """
    Test that tank movement and firing work as expected.
    
    This test verifies that the tank's move and fire methods
    can be called without errors and return expected values.
    """
    # Create a tank
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Test movement
    try:
        tank.move()
        # Movement should not raise an exception
        assert True  # If we reach here, movement succeeded
    except Exception as e:
        raise AssertionError(f"Tank movement failed: {e}")
    
    # Test firing
    try:
        result = tank.fire()
        # Firing should return a string message
        assert isinstance(result, str)
        assert result == "Projectile fired"
    except Exception as e:
        raise AssertionError(f"Tank firing failed: {e}")


def test_projectile_movement_and_interaction():
    """
    Test that projectile movement and interaction work as expected.
    
    This test verifies that the projectile's move and interact methods
    can be called without errors and return expected values.
    """
    # Create a projectile
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=10.0)
    
    # Test movement
    try:
        projectile.move()
        # Movement should not raise an exception
        assert True  # If we reach here, movement succeeded
    except Exception as e:
        raise AssertionError(f"Projectile movement failed: {e}")
    
    # Test interaction
    try:
        result = projectile.interact()
        # Interaction should return a string message
        assert isinstance(result, str)
        assert result == "Interaction completed"
    except Exception as e:
        raise AssertionError(f"Projectile interaction failed: {e}")


def test_game_state_management():
    """
    Test that game state management works correctly.
    
    This test verifies that the state manager can update and retrieve
    game state information properly.
    """
    # Create a state manager
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    expected_initial = {"score": 0, "round": 1, "game_over": False}
    assert initial_state == expected_initial
    
    # Test updating state
    try:
        state.update()
        updated_state = state.get_state()
        # After update, round should increment and score should increase
        assert updated_state["round"] == 2
        assert updated_state["score"] == 10
        assert updated_state["game_over"] == False
    except Exception as e:
        raise AssertionError(f"Game state update failed: {e}")
    
    # Test resetting state
    try:
        state.reset()
        reset_state = state.get_state()
        assert reset_state == expected_initial
    except Exception as e:
        raise AssertionError(f"Game state reset failed: {e}")


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_simple_collision_detection()
    test_tank_movement_and_firing()
    test_projectile_movement_and_interaction()
    test_game_state_management()
    print("All tests passed!")