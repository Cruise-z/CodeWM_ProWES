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
    """Test that the game can be instantiated and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run (no exceptions thrown)
    try:
        # We don't actually run the game loop here since it would be infinite
        # But we can verify the method exists and doesn't throw an error
        game.run()
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"


def test_collision_detection_rule():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create collision detector
    collision = Collision()
    
    # The collision detection should return a boolean value
    result = collision.detect()
    
    # Verify the result is a boolean
    assert isinstance(result, bool)
    
    # Since we're using mock data, we can verify the expected behavior
    # Based on the mock implementation in collision.py:
    # tank_position = (0.0, 0.0)
    # projectile_position = (1.0, 1.0)
    # distance_squared = 2.0
    # collision_threshold = 1.0
    # 2.0 > 1.0*1.0 = 1.0, so collision should be False
    assert result is False, "Expected no collision with the current mock positions"


def test_state_update_rule():
    """Test one small core rule: game state update functionality."""
    # Create state manager
    state = State()
    
    # Store initial state
    initial_score = state._game_data["score"]
    initial_round = state._game_data["round"]
    initial_game_over = state._game_data["game_over"]
    
    # Update the state
    state.update()
    
    # Verify that the state was updated correctly
    assert state._game_data["score"] == initial_score + 10
    assert state._game_data["round"] == initial_round + 1
    assert state._game_data["game_over"] == initial_game_over
    
    # Test game over condition
    state._game_data["health"] = 0
    state.update()
    assert state._game_data["game_over"] is True


def test_tank_movement_and_firing():
    """Test tank movement and firing functionality."""
    # Create tank
    tank = Tank()
    
    # Verify tank initialization
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0
    
    # Verify that move and fire methods exist and don't raise exceptions
    try:
        tank.move()
        tank.fire()
    except Exception as e:
        assert False, f"Tank methods raised an exception: {e}"


def test_projectile_movement_and_interaction():
    """Test projectile movement and interaction functionality."""
    # Create projectile
    projectile = Projectile()
    
    # Verify projectile initialization
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0
    
    # Verify that move and interact methods exist and don't raise exceptions
    try:
        projectile.move()
        projectile.interact()
    except Exception as e:
        assert False, f"Projectile methods raised an exception: {e}"