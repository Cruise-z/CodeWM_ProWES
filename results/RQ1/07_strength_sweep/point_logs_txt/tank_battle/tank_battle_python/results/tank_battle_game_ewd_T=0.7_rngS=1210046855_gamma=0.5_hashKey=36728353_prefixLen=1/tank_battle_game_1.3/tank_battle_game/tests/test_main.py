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


def test_core_collision_rule():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create test tank and projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection when objects are close
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test collision detection when objects are far apart
    projectile_far = Projectile(position=(2.0, 2.0))
    result = collision.detect(tank, projectile_far)
    assert result is False
    
    # Test multiple collisions
    tanks = [Tank(position=(0.0, 0.0)), Tank(position=(5.0, 5.0))]
    projectiles = [Projectile(position=(0.5, 0.5)), Projectile(position=(6.0, 6.0))]
    
    collisions = collision.detect_multiple(tanks, projectiles)
    assert len(collisions) == 1
    assert collisions[0] == (0, 0)
    
    # Test no collisions
    tanks_no_collision = [Tank(position=(0.0, 0.0)), Tank(position=(10.0, 10.0))]
    projectiles_no_collision = [Projectile(position=(5.0, 5.0)), Projectile(position=(15.0, 15.0))]
    
    collisions = collision.detect_multiple(tanks_no_collision, projectiles_no_collision)
    assert len(collisions) == 0


def test_game_run_method():
    """Test that the game run method executes without error."""
    # Create a game instance
    game = Game()
    
    # This test primarily ensures that the method can be called
    # without raising exceptions. The actual behavior is tested
    # through the individual component tests.
    try:
        game.run()
        # If we reach here, the method executed without raising an exception
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        assert False, f"Game.run() raised an exception: {e}"


def test_state_management():
    """Test basic state management functionality."""
    # Create state manager
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['round'] == 1
    assert initial_state['is_game_over'] is False
    assert initial_state['winner'] is None
    
    # Test updating state
    state.update()
    updated_state = state.get_state()
    assert updated_state['round'] == 2
    
    # Test setting state
    new_state = {'score': 100, 'round': 5, 'is_game_over': True}
    state.set_state(new_state)
    retrieved_state = state.get_state()
    assert retrieved_state['score'] == 100
    assert retrieved_state['round'] == 5
    assert retrieved_state['is_game_over'] is True
    
    # Test resetting state
    state.reset()
    reset_state = state.get_state()
    assert reset_state['score'] == 0
    assert reset_state['round'] == 1
    assert reset_state['is_game_over'] is False
    assert reset_state['winner'] is None


if __name__ == "__main__":
    # Run the tests when this file is executed directly
    test_runtime_wiring()
    test_core_collision_rule()
    test_game_run_method()
    test_state_management()
    print("All tests passed!")