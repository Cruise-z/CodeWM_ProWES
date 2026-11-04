"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all modules can be imported and that the core classes
    can be instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that components can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify that the game has the required components
    assert game.tank is not None
    assert game.projectile is None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that the tank has the required attributes
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.angle == 0.0
    assert tank.can_fire_flag is True
    
    # Verify that the projectile has the required attributes
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.velocity_x == 1.0
    assert projectile.velocity_y == 1.0
    
    # Verify that the collision detector has the required attributes
    assert collision.collision_threshold == 1.0
    
    # Verify that the state has the required attributes
    assert state.score == 0
    assert state.lives == 3
    assert state.level == 1
    assert state.game_over is False
    assert state.won is False


def test_core_collision_rule():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection logic works correctly
    for the basic scenario where a projectile is close enough to a tank
    to trigger a collision.
    """
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at position (0.5, 0.5) which should collide
    # given the default collision threshold of 1.0
    projectile = Projectile(0.5, 0.5)
    
    # Create collision detector
    collision = Collision()
    
    # Check that collision is detected
    assert collision.detect(tank, projectile) is True
    
    # Create a projectile further away that should not collide
    projectile_far = Projectile(2.0, 2.0)
    
    # Check that no collision is detected
    assert collision.detect(tank, projectile_far) is False
    
    # Test with a projectile right at the threshold
    projectile_threshold = Projectile(1.0, 1.0)
    
    # Check that collision is detected at exactly the threshold
    assert collision.detect(tank, projectile_threshold) is True


def test_game_state_update():
    """
    Test that game state updates correctly after a collision.
    
    This test verifies that the state management logic correctly
    updates the game state variables when a collision occurs.
    """
    # Create a state object
    state = State()
    
    # Verify initial state
    assert state.score == 0
    assert state.lives == 3
    assert state.level == 1
    assert state.game_over is False
    assert state.won is False
    
    # Update state (simulating a collision)
    state.update()
    
    # Verify state has been updated correctly
    assert state.score == 10  # Score should increase by 10
    assert state.lives == 2   # Lives should decrease by 1
    assert state.level == 1   # Level should remain the same
    assert state.game_over is False  # Game should not be over yet
    assert state.won is False   # Game should not be won yet
    
    # Simulate more collisions until game over
    state.update()  # Second collision
    assert state.lives == 1
    assert state.game_over is False
    
    state.update()  # Third collision - game over
    assert state.lives == 0
    assert state.game_over is True
    assert state.won is False
    
    # Reset the state
    state.reset()
    
    # Verify state has been reset correctly
    assert state.score == 0
    assert state.lives == 3
    assert state.level == 1
    assert state.game_over is False
    assert state.won is False


def test_tank_movement_and_firing():
    """
    Test tank movement and firing functionality.
    
    This test verifies that the tank can move and fire projectiles correctly.
    """
    # Create a tank
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y + 1.0
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that projectile was created and fire flag was reset
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.can_fire_flag is False
    
    # Try to fire again (should return None)
    second_projectile = tank.fire()
    assert second_projectile is None
    
    # Reset fire flag and try again
    tank.can_fire_flag = True
    third_projectile = tank.fire()
    assert third_projectile is not None
    assert tank.can_fire_flag is False