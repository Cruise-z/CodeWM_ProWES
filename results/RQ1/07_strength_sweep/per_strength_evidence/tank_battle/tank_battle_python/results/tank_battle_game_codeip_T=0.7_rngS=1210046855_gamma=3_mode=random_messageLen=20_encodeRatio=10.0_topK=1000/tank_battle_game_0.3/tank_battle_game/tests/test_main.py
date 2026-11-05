"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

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
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run (no exceptions thrown)
    try:
        # We don't actually run the full game loop here since it would
        # require more complex mocking, but we verify the method exists
        # and can be called without error
        game.run()
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"


def test_collision_detection_rule():
    """
    Test the collision detection rule with a simple scenario.
    
    This tests one small core rule: detecting collisions between tank and projectiles.
    """
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (0.5, 0.5) - within collision radius
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create another projectile at position (2.0, 2.0) - outside collision radius
    distant_projectile = Projectile(position=(2.0, 2.0))
    
    # Create collision detector
    collision_detector = Collision()
    
    # Test collision detection with close projectile
    result = collision_detector.detect(tank, [projectile])
    assert result is True, "Should detect collision with nearby projectile"
    
    # Test collision detection with distant projectile
    result = collision_detector.detect(tank, [distant_projectile])
    assert result is False, "Should not detect collision with distant projectile"
    
    # Test collision detection with both projectiles
    result = collision_detector.detect(tank, [projectile, distant_projectile])
    assert result is True, "Should detect collision when at least one projectile is close"
    
    # Test collision detection with no projectiles
    result = collision_detector.detect(tank, [])
    assert result is False, "Should not detect collision with empty projectile list"


def test_game_state_update_rule():
    """
    Test the game state update rule.
    
    This tests one small core rule: updating game state variables.
    """
    # Create a state manager
    state_manager = State()
    
    # Verify initial state
    initial_data = state_manager.game_data
    assert initial_data['score'] == 0
    assert initial_data['health'] == 100
    assert initial_data['level'] == 1
    assert initial_data['game_over'] is False
    
    # Update the state
    state_manager.update()
    
    # Verify updated state
    updated_data = state_manager.game_data
    assert updated_data['score'] == 10  # Score should increase by 10
    assert updated_data['health'] == 100  # Health should remain unchanged
    assert updated_data['level'] == 1  # Level should remain at 1 (score < 100)
    assert updated_data['game_over'] is False  # Game should not be over
    
    # Update state again to trigger level up
    state_manager.update()
    updated_data = state_manager.game_data
    assert updated_data['score'] == 20
    assert updated_data['level'] == 2  # Level should increase to 2 (score >= 100)
    
    # Reset the state
    state_manager.reset()
    
    # Verify reset state
    reset_data = state_manager.game_data
    assert reset_data['score'] == 0
    assert reset_data['health'] == 100
    assert reset_data['level'] == 1
    assert reset_data['game_over'] is False


def test_tank_movement_and_firing():
    """
    Test tank movement and firing functionality.
    
    This verifies that tank methods can be called without errors.
    """
    # Create a tank
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Verify initial properties
    assert tank.position == (1.0, 1.0)
    assert tank.direction == 45.0
    
    # Test movement (should not raise exception)
    try:
        tank.move()
    except Exception as e:
        assert False, f"Tank.move() raised an exception: {e}"
    
    # Test firing (should not raise exception)
    try:
        tank.fire()
    except Exception as e:
        assert False, f"Tank.fire() raised an exception: {e}"


def test_projectile_movement_and_interaction():
    """
    Test projectile movement and interaction functionality.
    
    This verifies that projectile methods can be called without errors.
    """
    # Create a projectile
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Verify initial properties
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test movement (should not raise exception)
    try:
        projectile.move()
    except Exception as e:
        assert False, f"Projectile.move() raised an exception: {e}"
    
    # Test interaction (should not raise exception)
    try:
        projectile.interact()
    except Exception as e:
        assert False, f"Projectile.interact() raised an exception: {e}"