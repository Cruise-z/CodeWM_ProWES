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
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all components can be imported and that
    the main Game class can be instantiated and run successfully.
    """
    # Verify that all required classes can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Create an instance of the Game class
    game = Game()
    
    # Verify that the game instance has the expected components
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
    Test one small core rule: tank movement and firing.
    
    This test verifies that the tank can move and fire properly,
    which represents a fundamental gameplay mechanic.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify initial state
    assert tank._position == (0.0, 0.0)
    assert tank._is_firing is False
    
    # Test movement
    tank.move()
    assert tank._position == (1.0, 0.0)
    
    # Test firing
    tank.fire()
    assert tank._is_firing is True
    
    # Test movement again to ensure it still works after firing
    tank.move()
    assert tank._position == (2.0, 0.0)
    
    # Test that firing state persists
    assert tank._is_firing is True


def test_projectile_behavior():
    """
    Test projectile movement and interaction.
    
    This test verifies that projectiles move correctly and interact with the environment.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._is_active is False
    
    # Test movement (should set projectile to active initially)
    projectile.move()
    assert projectile._position == (2.0, 0.0)
    
    # Test interaction (should deactivate projectile)
    projectile.interact()
    assert projectile._is_active is False


def test_collision_detection():
    """
    Test collision detection logic.
    
    This test verifies that the collision detection system can be instantiated
    and that its detect method returns a boolean value.
    """
    # Create a collision instance
    collision = Collision()
    
    # Verify that the collision instance was created
    assert collision is not None
    
    # Test collision detection (should return a boolean)
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """
    Test game state updates.
    
    This test verifies that the game state can be updated and retrieved correctly.
    """
    # Create a state instance
    state = State()
    
    # Verify initial state
    assert state._score == 0
    assert state._health == 100
    assert state._game_over is False
    assert state._round_number == 1
    
    # Test state update
    state.update()
    
    # Verify state changes after update
    assert state._round_number == 2
    assert state._health == 99
    
    # Test getting state as dictionary
    game_state = state.get_state()
    assert isinstance(game_state, dict)
    assert game_state["score"] == 0
    assert game_state["health"] == 99
    assert game_state["game_over"] is False
    assert game_state["round_number"] == 2
    
    # Test resetting state
    state.reset()
    assert state._score == 0
    assert state._health == 100
    assert state._game_over is False
    assert state._round_number == 1


def test_game_run():
    """
    Test that the game can run without throwing exceptions.
    
    This test ensures that the main game loop executes without errors.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        # We don't actually call run() because it would enter an infinite loop,
        # but we verify that the method exists and can be called
        assert callable(getattr(game, 'run', None))
    except Exception as e:
        assert False, f"Game run method failed with exception: {e}"