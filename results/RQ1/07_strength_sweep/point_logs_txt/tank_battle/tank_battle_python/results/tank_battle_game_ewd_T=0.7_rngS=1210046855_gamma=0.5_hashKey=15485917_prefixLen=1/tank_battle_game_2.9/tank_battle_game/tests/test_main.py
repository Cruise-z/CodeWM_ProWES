"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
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
    Test that the game components can be instantiated and wired together correctly.
    
    This test ensures that the basic runtime setup works as expected,
    verifying that all components can be imported and instantiated without errors.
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
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_core_rule():
    """
    Test one small core rule: tank movement.
    
    This test verifies that the tank movement functionality works as expected
    by checking that the tank's position changes after calling move().
    """
    # Create a tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify that the tank moved
    assert tank.x > initial_x or tank.y > initial_y, "Tank should have moved"
    
    # Verify that the tank's position changed
    assert tank.x != initial_x or tank.y != initial_y, "Tank position should have changed"


def test_collision_detection():
    """
    Test collision detection functionality.
    
    This test verifies that the collision detection component works as expected
    by checking that the detect() method can be called and returns a boolean value.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Call detect method
    result = collision.detect()
    
    # Verify that the method returns a boolean
    assert isinstance(result, bool), "Collision detection should return a boolean"


def test_state_update():
    """
    Test game state update functionality.
    
    This test verifies that the state management component works as expected
    by checking that the update() method can be called and modifies state appropriately.
    """
    # Create a state manager instance
    state = State()
    
    # Store initial health
    initial_health = state.health
    
    # Update state with no collision
    state.update(False)
    
    # Verify that health remains unchanged when no collision occurs
    assert state.health == initial_health, "Health should remain unchanged when no collision occurs"
    
    # Update state with collision
    state.update(True)
    
    # Verify that health decreases when collision occurs
    assert state.health == initial_health - 10, "Health should decrease by 10 when collision occurs"
    
    # Verify that score increases when collision occurs
    assert state.score == 10, "Score should increase by 10 when collision occurs"