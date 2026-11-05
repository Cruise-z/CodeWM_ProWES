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
        # We're not calling run() here because it would enter an infinite loop
        # Instead, we just verify the method exists and is callable
        assert callable(getattr(game, 'run'))
    except AttributeError:
        assert False, "Game.run() method does not exist"


def test_core_rule():
    """
    Test one small core rule: collision detection returns a boolean.
    
    This test verifies that the collision detection component behaves correctly
    by ensuring it returns a boolean value when detecting collisions.
    """
    # Create an instance of the Collision class
    collision = Collision()
    
    # Verify that the detect method exists and returns a boolean
    result = collision.detect()
    
    # Ensure that the result is a boolean
    assert isinstance(result, bool)
    
    # In this simple implementation, it should return False
    assert result is False


def test_tank_initialization():
    """
    Test that Tank can be initialized with default and custom parameters.
    
    This test verifies that the Tank class can be instantiated correctly
    with both default and custom initial values.
    """
    # Test default initialization
    tank_default = Tank()
    assert tank_default._position == (0.0, 0.0)
    assert tank_default._direction == 0.0
    
    # Test custom initialization
    tank_custom = Tank(position=(10.0, 20.0))
    assert tank_custom._position == (10.0, 20.0)
    assert tank_custom._direction == 0.0


def test_projectile_initialization():
    """
    Test that Projectile can be initialized with default and custom parameters.
    
    This test verifies that the Projectile class can be instantiated correctly
    with both default and custom initial values.
    """
    # Test default initialization
    projectile_default = Projectile()
    assert projectile_default._position == (0.0, 0.0)
    assert projectile_default._velocity == (0.0, 0.0)
    
    # Test custom initialization
    projectile_custom = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    assert projectile_custom._position == (5.0, 15.0)
    assert projectile_custom._velocity == (2.0, 3.0)


def test_state_initialization():
    """
    Test that State can be initialized and manages game data correctly.
    
    This test verifies that the State class can be instantiated correctly
    and provides access to game data through appropriate methods.
    """
    # Test default initialization
    state = State()
    
    # Verify initial game data structure
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    
    actual_data = state.get_state()
    assert actual_data == expected_data
    
    # Test setting custom state
    new_state_data = {
        "score": 100,
        "round": 2,
        "game_over": True,
        "winner": "Player 1"
    }
    
    state.set_state(new_state_data)
    updated_data = state.get_state()
    assert updated_data == new_state_data