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
    """Test that the main game components can be instantiated and wired together."""
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Create the game with these components
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create test tank and projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test collision detection when objects are too far apart
    projectile_far = Projectile(position=(2.0, 2.0))
    result = collision.detect(tank, projectile_far)
    assert result is False


def test_game_run_method_exists():
    """Test that the game run method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, the method exists and doesn't crash
    except Exception:
        assert False, "Game.run() should not raise an exception"


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['round'] == 1
    assert initial_state['is_game_over'] is False
    assert initial_state['winner'] is None
    
    # Test state update
    state.update()
    updated_state = state.get_state()
    assert updated_state['score'] == 0  # No changes in current implementation
    
    # Test state reset
    state.set_state({'score': 500, 'health': 50})
    state.reset()
    reset_state = state.get_state()
    assert reset_state['score'] == 0
    assert reset_state['health'] == 100
    assert reset_state['round'] == 1
    assert reset_state['is_game_over'] is False
    assert reset_state['winner'] is None