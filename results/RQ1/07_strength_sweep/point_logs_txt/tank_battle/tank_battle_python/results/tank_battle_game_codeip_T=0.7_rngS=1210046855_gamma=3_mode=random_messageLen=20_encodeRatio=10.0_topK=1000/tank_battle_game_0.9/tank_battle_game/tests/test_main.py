"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all components can be imported and instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of game components
    game = Game()
    assert game is not None
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies the basic collision detection functionality
    between a tank and a projectile.
    """
    # Create instances of the core components
    collision_detector = Collision()
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5)
    
    # Test collision detection with default radii
    tank_pos = (tank._x, tank._y)
    proj_pos = (projectile._x, projectile._y)
    
    # Since tank is at (0,0) and projectile is at (0.5, 0.5),
    # the distance is sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707
    # With tank_radius=1.0 and projectile_radius=0.5, sum of radii = 1.5
    # Since 0.707 < 1.5, collision should occur
    result = collision_detector.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test with positions that shouldn't collide
    # Move projectile further away
    projectile._x = 2.0
    projectile._y = 2.0
    proj_pos = (projectile._x, projectile._y)
    
    # Distance is sqrt(2^2 + 2^2) = sqrt(8) ≈ 2.828
    # With sum of radii = 1.5, no collision should occur
    result = collision_detector.detect(tank_pos, proj_pos)
    assert result is False


def test_game_run_method():
    """
    Test that the game's run method executes without error.
    
    This test verifies that the main game loop can be executed
    without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        # If we reach here, the run method executed successfully
        assert True
    except Exception as e:
        # If an exception occurred, fail the test
        assert False, f"Game run method raised an exception: {e}"


def test_tank_movement():
    """
    Test that tank movement works correctly.
    
    This test verifies the basic movement functionality of the Tank class.
    """
    tank = Tank(x=1.0, y=1.0)
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Check that position changed correctly
    # Movement logic: x += distance * 0.1, y += distance * 0.1
    expected_x = initial_x + 2.0 * 0.1
    expected_y = initial_y + 2.0 * 0.1
    
    assert tank._x == expected_x
    assert tank._y == expected_y


def test_projectile_movement():
    """
    Test that projectile movement works correctly.
    
    This test verifies the basic movement functionality of the Projectile class.
    """
    projectile = Projectile(x=1.0, y=1.0, speed=2.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Check that position changed correctly
    # Movement logic: x += move_distance * 0.1, y += move_distance * 0.1
    expected_x = initial_x + 3.0 * 0.1
    expected_y = initial_y + 3.0 * 0.1
    
    assert projectile._x == expected_x
    assert projectile._y == expected_y


def test_state_update():
    """
    Test that game state updates work correctly.
    
    This test verifies the basic state update functionality.
    """
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with a projectile hit
    state.update(event="projectile_hit")
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 100
    assert updated_state["round"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Update state with tank damage
    state.update(event="tank_damage")
    
    # Check updated state after damage
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 80
    assert updated_state["round"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Reset state
    state.reset()
    
    # Check that state was reset
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None