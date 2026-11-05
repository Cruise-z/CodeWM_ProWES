"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Test that Projectile can be instantiated with parameters
    projectile = Projectile(0.0, 0.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_detection_rule():
    """
    Test the core collision detection rule.
    
    This test verifies that the collision detection logic works correctly
    for the basic scenario where a projectile and tank are close enough to collide.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at position (0.5, 0.5) - within collision threshold
    projectile = Projectile(0.5, 0.5)
    
    # Test collision detection - should return True since distance is less than threshold
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Create a projectile at position (2.0, 2.0) - outside collision threshold
    projectile_far = Projectile(2.0, 2.0)
    
    # Test collision detection - should return False since distance is greater than threshold
    result_far = collision.detect(tank, projectile_far)
    assert result_far is False


def test_game_state_update_rule():
    """
    Test the core game state update rule.
    
    This test verifies that the game state updates correctly when a collision occurs.
    """
    # Create a state manager
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["lives"] == 3
    assert initial_state["game_over"] is False
    assert initial_state["won"] is False
    
    # Update state (simulating a collision)
    state.update()
    
    # Verify updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["lives"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["won"] is False
    
    # Continue updating to trigger game over condition
    state.update()
    state.update()
    
    # Verify game over state
    final_state = state.get_state()
    assert final_state["lives"] == 0
    assert final_state["game_over"] is True
    assert final_state["won"] is False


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
    
    # Verify position changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y + 1.0
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank cannot fire again immediately
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.can_fire() is False
    
    # Try to fire again (should return None)
    second_fire = tank.fire()
    assert second_fire is None
    
    # Reset tank to allow firing
    tank.can_fire_flag = True
    
    # Fire again
    third_fire = tank.fire()
    assert third_fire is not None
    assert isinstance(third_fire, Projectile)
    assert tank.can_fire() is False


def test_projectile_movement():
    """
    Test projectile movement functionality.
    
    This test verifies that projectiles move correctly through the game world.
    """
    # Create a projectile at position (1.0, 1.0)
    projectile = Projectile(1.0, 1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed according to velocity
    assert projectile.x == initial_x + projectile.velocity_x
    assert projectile.y == initial_y + projectile.velocity_y
    
    # Verify position getter works correctly
    pos = projectile.get_position()
    assert pos[0] == projectile.x
    assert pos[1] == projectile.y


def test_game_integration():
    """
    Test integration of all components in a simple game cycle.
    
    This test verifies that all game components work together in a basic scenario.
    """
    # Create a full game instance
    game = Game()
    
    # Verify game components are properly initialized
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Simulate a simple game step
    # Move tank
    game.tank.move()
    
    # Fire projectile
    if game.tank.can_fire():
        game.projectile = game.tank.fire()
    
    # Move projectile if exists
    if game.projectile:
        game.projectile.move()
        game.projectile.interact()
        
        # Check for collision (this should not happen in simple test)
        collision_detected = game.collision.detect(game.tank, game.projectile)
        assert collision_detected is False
    
    # Verify state hasn't changed yet (no actual collision occurred)
    current_state = game.state.get_state()
    assert current_state["score"] == 0
    assert current_state["lives"] == 3
    assert current_state["game_over"] is False