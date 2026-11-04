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
    verifying that all required classes can be imported and instantiated
    without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of game components
    game = Game()
    assert game is not None
    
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


def test_core_rule():
    """
    Test one small core rule of the game.
    
    This test verifies a simple core rule: that the collision detection
    can be called without errors and returns a boolean value.
    """
    # Create instances of the core components
    collision = Collision()
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    
    # Test collision detection with no obstacles
    result = collision.detect(tank_pos, proj_pos)
    assert isinstance(result, bool)
    
    # Test collision detection with obstacles
    obstacles = [(1.0, 1.0)]
    result_with_obstacles = collision.detect(tank_pos, proj_pos, obstacles)
    assert isinstance(result_with_obstacles, bool)
    
    # Test collision when projectile is very close to tank
    close_proj_pos = (0.1, 0.1)
    result_close = collision.detect(tank_pos, close_proj_pos)
    assert isinstance(result_close, bool)
    
    # Test collision when projectile hits an obstacle
    obstacle_proj_pos = (1.2, 1.2)
    result_obstacle_hit = collision.detect(tank_pos, obstacle_proj_pos, obstacles)
    assert isinstance(result_obstacle_hit, bool)


def test_game_run_method():
    """
    Test that the game's run method executes without errors.
    
    This test verifies that the main game loop can be executed
    without throwing exceptions.
    """
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        assert False, f"Game run method raised an exception: {e}"


if __name__ == "__main__":
    # Run the tests when the script is executed directly
    test_runtime_wiring()
    test_core_rule()
    test_game_run_method()
    print("All tests passed!")