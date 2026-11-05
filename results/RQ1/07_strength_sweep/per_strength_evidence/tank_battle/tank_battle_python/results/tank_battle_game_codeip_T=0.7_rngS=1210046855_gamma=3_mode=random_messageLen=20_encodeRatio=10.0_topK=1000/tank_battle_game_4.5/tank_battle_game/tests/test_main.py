"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol specification.
"""

import sys
import os

# Add the project root to the Python path
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test verifies the basic runtime wiring of the game modules.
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
    
    # Test that Game components are properly initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    
    This test verifies that the collision detection logic works correctly
    for a projectile that goes out of bounds.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a projectile that is out of bounds
    # This projectile will be outside the default boundaries (0-100, 0-100)
    projectile = Projectile(-1.0, 50.0)  # x is negative, should trigger collision
    
    # Check if collision is detected
    assert collision.detect(projectile) is True
    
    # Create another projectile inside bounds
    projectile2 = Projectile(50.0, 50.0)
    
    # Check that no collision is detected for this one
    assert collision.detect(projectile2) is False
    
    # Create a projectile at the boundary
    projectile3 = Projectile(100.0, 50.0)  # At maximum x boundary
    
    # Check that collision is detected
    assert collision.detect(projectile3) is True


def test_core_rule_projectile_movement():
    """
    Test one small core rule: projectile movement.
    
    This test verifies that projectiles move correctly according to their velocity.
    """
    # Create a projectile at position (0, 0)
    projectile = Projectile(0.0, 0.0)
    
    # Get initial position
    initial_pos = projectile.get_position()
    assert initial_pos == (0.0, 0.0)
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed according to velocity
    new_pos = projectile.get_position()
    assert new_pos == (5.0, 0.0)  # Should have moved 5 units in x direction


def test_core_rule_tank_firing():
    """
    Test one small core rule: tank firing.
    
    This test verifies that tanks can fire projectiles and that firing
    resets the fire capability.
    """
    # Create a tank
    tank = Tank()
    
    # Check that tank can initially fire
    assert tank.can_fire() is True
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that tank can no longer fire immediately after
    assert tank.can_fire() is False
    
    # Fire again (should return None)
    projectile2 = tank.fire()
    assert projectile2 is None


def test_game_state_update():
    """
    Test the game state update functionality.
    
    This test verifies that the game state is updated correctly when
    a collision occurs.
    """
    # Create a state manager
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["lives"] == 3
    assert initial_state["is_game_over"] is False
    
    # Update state (simulating a collision)
    state.update()
    
    # Check that state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 10  # Score should increase by 10
    assert updated_state["lives"] == 2  # Lives should decrease by 1
    assert updated_state["is_game_over"] is False  # Game should not be over yet
    
    # Update state again to make lives 0
    state.update()
    state.update()
    
    # Check that game is now over
    final_state = state.get_state()
    assert final_state["lives"] == 0
    assert final_state["is_game_over"] is True


def test_game_integration():
    """
    Test integration of core game components.
    
    This test verifies that the main game components work together correctly.
    """
    # Create a game instance
    game = Game()
    
    # Verify initial state
    assert game.tank is not None
    assert game.projectile is None
    assert game.collision is not None
    assert game.state is not None
    
    # Move the tank
    game.tank.move()
    
    # Check that tank moved
    # Note: In our simple implementation, tank moves by (1,1) each time
    # We cannot directly test this without exposing internal state,
    # but we can verify the method call doesn't crash
    
    # Fire projectile
    projectile = game.tank.fire()
    assert projectile is not None
    assert game.projectile is projectile
    
    # Move projectile
    game.projectile.move()
    
    # Check collision (should detect boundary hit)
    collision_detected = game.collision.detect(game.projectile)
    assert collision_detected is True
    
    # Update state due to collision
    game.state.update()
    
    # Verify state was updated
    current_state = game.state.get_state()
    assert current_state["score"] == 10
    assert current_state["lives"] == 2