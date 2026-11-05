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


def test_runtime_wiring() -> None:
    """Test that the game can be instantiated and run without errors."""
    # Verify that we can import and instantiate all required classes
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule() -> None:
    """Test the basic collision detection rule."""
    collision_detector = Collision()
    
    # Test collision when objects are close enough
    tank_pos = (0.0, 0.0)
    projectile_pos = (0.5, 0.5)
    result = collision_detector.detect(tank_pos, projectile_pos, collision_distance=1.0)
    assert result is True
    
    # Test no collision when objects are too far apart
    tank_pos = (0.0, 0.0)
    projectile_pos = (2.0, 2.0)
    result = collision_detector.detect(tank_pos, projectile_pos, collision_distance=1.0)
    assert result is False
    
    # Test invalid input returns None
    result = collision_detector.detect("invalid", projectile_pos, collision_distance=1.0)
    assert result is None
    
    result = collision_detector.detect(tank_pos, "invalid", collision_distance=1.0)
    assert result is None


def test_core_state_update() -> None:
    """Test the basic game state update rule."""
    state_manager = State()
    
    # Verify initial state
    initial_state = state_manager.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['round'] == 1
    assert initial_state['game_over'] is False
    assert initial_state['winner'] is None
    
    # Test collision event
    state_manager.update(event='collision')
    updated_state = state_manager.get_state()
    assert updated_state['health'] == 90
    assert updated_state['game_over'] is False
    
    # Test game over condition
    state_manager.reset()
    for _ in range(10):
        state_manager.update(event='collision')
    final_state = state_manager.get_state()
    assert final_state['game_over'] is True
    assert final_state['winner'] == 'enemy'
    
    # Test shot fired event
    state_manager.reset()
    state_manager.update(event='shot_fired')
    shot_state = state_manager.get_state()
    assert shot_state['score'] == 5


def test_game_integration() -> None:
    """Test integration of core game components."""
    game = Game()
    
    # Call the methods that exercise the core functionality
    # These calls should not raise exceptions
    try:
        game.run()
        # If we get here without exception, the integration test passes
        assert True
    except Exception as e:
        # If an exception occurs, fail the test
        assert False, f"Game integration failed with exception: {e}"