"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import all required modules as specified in the design
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the runtime entry point can be imported and executed without errors.
    
    This test ensures that the basic runtime wiring works correctly
    by checking that all necessary imports succeed and the main
    entry point can be called.
    """
    # Verify that all modules can be imported successfully
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that we can instantiate the Game class
    game = Game()
    assert game is not None
    
    # Test that the game components are properly initialized
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection logic works correctly
    with known inputs and expected outputs.
    """
    # Create instances of the core components
    collision_detector = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.0, 0.0))
    
    # Test case 1: Tank and projectile at the same position (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (0.0, 0.0)
    result = collision_detector.detect(tank_pos, proj_pos)
    assert result is True, "Tank and projectile at same position should collide"
    
    # Test case 2: Tank and projectile very close (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision_detector.detect(tank_pos, proj_pos)
    assert result is True, "Tank and projectile within collision radius should collide"
    
    # Test case 3: Tank and projectile far apart (should not collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision_detector.detect(tank_pos, proj_pos)
    assert result is False, "Tank and projectile far apart should not collide"
    
    # Test case 4: Tank and projectile exactly at collision radius (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (1.0, 0.0)
    result = collision_detector.detect(tank_pos, proj_pos)
    assert result is True, "Tank and projectile at exact collision radius should collide"


def test_game_component_interaction():
    """
    Test that the game components can be instantiated and their methods called.
    
    This test verifies that the core domain entities work as expected
    when instantiated and their methods invoked.
    """
    # Create game components
    tank = Tank(position=(10.0, 20.0))
    projectile = Projectile(position=(5.0, 15.0))
    collision_detector = Collision()
    game_state = State()
    
    # Test that tank methods can be called
    tank.move()
    tank.fire()
    
    # Test that projectile methods can be called
    projectile.move()
    projectile.interact()
    
    # Test that collision detection works
    result = collision_detector.detect((0.0, 0.0), (0.5, 0.5))
    assert isinstance(result, bool)
    
    # Test that state management works
    game_state.update()
    state_data = game_state.get_state()
    assert isinstance(state_data, dict)
    assert 'score' in state_data
    assert 'health' in state_data
    assert 'round' in state_data
    assert 'game_over' in state_data