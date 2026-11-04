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
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all components can be imported and that
    the main game class can be instantiated and run without throwing exceptions.
    """
    # Create an instance of the Game class
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without errors
    # Note: This test doesn't actually run the full game loop,
    # but rather ensures the method exists and can be called
    try:
        # We're not actually calling run() here because it would enter
        # an infinite loop, but we verify the method exists and is callable
        assert callable(getattr(game, 'run'))
    except AttributeError:
        assert False, "Game.run() method does not exist"


def test_core_rule():
    """
    Test one small core rule: collision detection returns a boolean.
    
    This test verifies that the collision detection component behaves
    as expected according to the design specification.
    """
    # Create an instance of the Collision class
    collision = Collision()
    
    # Verify that the detect method exists and returns a boolean
    result = collision.detect()
    
    # Verify that the result is a boolean (as specified in the docstring)
    assert isinstance(result, bool)
    
    # Since this is a placeholder implementation, we expect False
    # (this may change in future implementations)
    assert result is False


def test_tank_initialization():
    """
    Test that the tank can be initialized with default and custom parameters.
    """
    # Test default initialization
    tank = Tank()
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0
    
    # Test custom initialization
    custom_position = (10.0, 20.0)
    tank_custom = Tank(position=custom_position)
    assert tank_custom._position == custom_position
    assert tank_custom._direction == 0.0


def test_projectile_initialization():
    """
    Test that the projectile can be initialized with default and custom parameters.
    """
    # Test default initialization
    projectile = Projectile()
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)
    
    # Test custom initialization
    custom_position = (5.0, 15.0)
    custom_velocity = (2.0, 3.0)
    projectile_custom = Projectile(
        position=custom_position,
        velocity=custom_velocity
    )
    assert projectile_custom._position == custom_position
    assert projectile_custom._velocity == custom_velocity


def test_state_initialization():
    """
    Test that the state can be initialized correctly.
    """
    # Create an instance of the State class
    state = State()
    
    # Verify that the initial game data is set correctly
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    
    actual_data = state.get_state()
    assert actual_data == expected_data
    
    # Verify that the state can be updated
    new_data = {"score": 100, "round": 2}
    state.set_state(new_data)
    
    updated_data = state.get_state()
    assert updated_data["score"] == 100
    assert updated_data["round"] == 2
    assert updated_data["game_over"] is False
    assert updated_data["winner"] is None


def test_game_components_interaction():
    """
    Test that all game components work together as expected.
    
    This test ensures that the Game class properly initializes and
    contains all required components.
    """
    # Create an instance of the Game class
    game = Game()
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify types of components
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that methods exist on components
    assert callable(getattr(game._tank, 'move', None))
    assert callable(getattr(game._tank, 'fire', None))
    assert callable(getattr(game._projectile, 'move', None))
    assert callable(getattr(game._projectile, 'interact', None))
    assert callable(getattr(game._collision, 'detect', None))
    assert callable(getattr(game._state, 'update', None))
    assert callable(getattr(game._state, 'get_state', None))
    assert callable(getattr(game._state, 'set_state', None))