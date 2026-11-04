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
    """Test that the main game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that the components are of the correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert isinstance(projectile, Projectile)


def test_core_collision_rule():
    """Test the basic collision detection rule."""
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at position (0.5, 0.5) - within collision threshold
    projectile = Projectile(0.5, 0.5)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # Should detect collision since distance is less than threshold
    assert result is True
    
    # Test with projectile outside threshold
    projectile.x = 2.0
    projectile.y = 2.0
    
    result = collision.detect(tank, projectile)
    
    # Should not detect collision since distance is greater than threshold
    assert result is False


def test_game_loop_components():
    """Test that the game loop can call all required methods."""
    # Create game instance
    game = Game()
    
    # Test that all methods can be called without error
    # Move tank
    game.tank.move()
    
    # Fire projectile (should work initially)
    projectile = game.tank.fire()
    
    # Move projectile if it was created
    if projectile:
        projectile.move()
        projectile.interact()
    
    # Check collision (this will not trigger state update in isolation)
    if projectile:
        collision_result = game.collision.detect(game.tank, projectile)
        assert isinstance(collision_result, bool)
    
    # Update state (this should work)
    game.state.update()
    
    # Verify state was updated
    state_dict = game.state.get_state()
    assert isinstance(state_dict, dict)
    assert "score" in state_dict
    assert "lives" in state_dict
    assert "level" in state_dict
    assert "game_over" in state_dict
    assert "won" in state_dict