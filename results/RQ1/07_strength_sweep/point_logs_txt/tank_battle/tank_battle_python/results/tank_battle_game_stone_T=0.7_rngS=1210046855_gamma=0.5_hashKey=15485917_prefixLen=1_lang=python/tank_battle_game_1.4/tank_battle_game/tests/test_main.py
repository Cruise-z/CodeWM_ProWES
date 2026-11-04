"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
import os

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that all the core modules can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all modules can be imported and classes can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object can be created
    assert isinstance(game, Game)
    
    # Verify that the tank object can be created
    assert isinstance(tank, Tank)
    
    # Verify that the projectile object can be created
    assert isinstance(projectile, Projectile)
    
    # Verify that the collision object can be created
    assert isinstance(collision, Collision)
    
    # Verify that the state object can be created
    assert isinstance(state, State)


def test_core_rule():
    """
    Test one small core rule of the game.
    
    This test verifies that the basic game loop functionality works,
    specifically testing that the run method executes without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # Call the run method and ensure it doesn't raise an exception
    try:
        result = game.run()
        # Verify that the run method returns the expected string
        assert result == "Game is running"
    except Exception as e:
        # If an exception occurs, fail the test
        assert False, f"Game.run() raised an exception: {e}"


def test_tank_movement():
    """
    Test tank movement functionality.
    
    This test verifies that the tank can perform movement actions.
    """
    # Create a tank instance
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify that the tank was initialized correctly
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0
    
    # Verify that the move method exists and can be called
    try:
        tank.move()
    except Exception as e:
        assert False, f"Tank.move() raised an exception: {e}"


def test_projectile_movement():
    """
    Test projectile movement functionality.
    
    This test verifies that the projectile can perform movement actions.
    """
    # Create a projectile instance
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # Verify that the projectile was initialized correctly
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (1.0, 2.0)
    
    # Verify that the move method exists and can be called
    try:
        projectile.move()
    except Exception as e:
        assert False, f"Projectile.move() raised an exception: {e}"


def test_collision_detection():
    """
    Test collision detection functionality.
    
    This test verifies that the collision system can be instantiated and used.
    """
    # Create a collision instance
    collision = Collision()
    
    # Verify that the collision object was created
    assert isinstance(collision, Collision)
    
    # Verify that the detect method exists and can be called
    try:
        result = collision.detect()
        # Since this is a stub implementation, we expect it to return False
        assert result is False
    except Exception as e:
        assert False, f"Collision.detect() raised an exception: {e}"


def test_state_management():
    """
    Test game state management functionality.
    
    This test verifies that the state system can be instantiated and used.
    """
    # Create a state instance
    state = State()
    
    # Verify that the state object was created
    assert isinstance(state, State)
    
    # Verify that the update method exists and can be called
    try:
        state.update()
    except Exception as e:
        assert False, f"State.update() raised an exception: {e}"
    
    # Verify that the get_state method works
    try:
        current_state = state.get_state()
        assert isinstance(current_state, dict)
        assert 'game_time' in current_state
        assert 'scores' in current_state
        assert 'health' in current_state
        assert 'round_number' in current_state
    except Exception as e:
        assert False, f"State.get_state() raised an exception: {e}"


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_runtime_wiring()
    test_core_rule()
    test_tank_movement()
    test_projectile_movement()
    test_collision_detection()
    test_state_management()
    print("All tests passed!")