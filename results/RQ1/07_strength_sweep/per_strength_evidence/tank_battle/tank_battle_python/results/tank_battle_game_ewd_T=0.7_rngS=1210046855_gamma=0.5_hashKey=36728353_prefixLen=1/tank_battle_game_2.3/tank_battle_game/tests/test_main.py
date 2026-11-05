"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    """Test that the game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct type
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """Test a small core rule: collision detection between tank and projectile."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (5, 5) - within collision threshold
    projectile = Projectile(position=(5.0, 5.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    
    # Since the distance between (0,0) and (5,5) is sqrt(50) ≈ 7.07,
    # which is less than our threshold of 10.0, a collision should be detected
    assert result is True


def test_game_loop_basic_execution():
    """Test that the game loop executes without errors."""
    # Create a game instance
    game = Game()
    
    # Call the run method - this should execute without raising exceptions
    # Note: This doesn't actually test game logic, just that the method exists
    # and can be called without error
    try:
        game.run()
        # If we get here, the method executed without raising an exception
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        assert False, f"Game.run() raised an exception: {e}"


def test_state_update():
    """Test basic state update functionality."""
    # Create a state instance
    state = State()
    
    # Verify initial state values
    assert state._game_data['score'] == 0
    assert state._game_data['health'] == 100
    assert state._game_data['level'] == 1
    assert state._game_data['game_over'] is False
    assert state._game_data['winner'] is None
    
    # Update the state
    state.update()
    
    # Verify that the state was updated appropriately
    # (In this simple case, no changes should occur unless health drops to 0 or score reaches 1000)
    assert state._game_data['score'] == 0
    assert state._game_data['health'] == 100
    assert state._game_data['level'] == 1
    assert state._game_data['game_over'] is False
    assert state._game_data['winner'] is None