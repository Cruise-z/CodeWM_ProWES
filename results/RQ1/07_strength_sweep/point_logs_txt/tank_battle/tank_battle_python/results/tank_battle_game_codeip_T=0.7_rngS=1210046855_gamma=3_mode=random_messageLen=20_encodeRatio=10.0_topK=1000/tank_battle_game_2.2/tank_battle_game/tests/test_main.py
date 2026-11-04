"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol specification.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main game components can be imported and instantiated.
    
    This test ensures that all the core modules can be imported correctly
    and that the main Game class can be instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_collision_detection():
    """
    Test the collision detection logic with a simple case.
    
    This test verifies that the collision detection works correctly
    for a basic scenario where a tank and projectile are close enough
    to trigger a collision.
    """
    # Create instances of the components
    collision = Collision()
    
    # Test case 1: Tank and projectile are close (should collide)
    tank_position = (0.0, 0.0)
    projectile_position = (0.5, 0.5)
    
    result = collision.detect(tank_position, projectile_position)
    assert result is True
    
    # Test case 2: Tank and projectile are far apart (should not collide)
    tank_position = (0.0, 0.0)
    projectile_position = (2.0, 2.0)
    
    result = collision.detect(tank_position, projectile_position)
    assert result is False
    
    # Test case 3: Tank and projectile are exactly at the collision boundary
    tank_position = (0.0, 0.0)
    projectile_position = (1.0, 0.0)
    
    result = collision.detect(tank_position, projectile_position)
    assert result is True


def test_game_state_management():
    """
    Test basic game state management functionality.
    
    This test verifies that the State class can be instantiated and
    that it properly manages game state data.
    """
    # Create a state instance
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['round'] == 1
    assert initial_state['game_over'] is False
    
    # Test updating state
    state.update()
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state['round'] == 2
    
    # Test setting custom state
    new_state = {'score': 100, 'health': 50, 'game_over': True}
    state.set_state(new_state)
    
    # Verify new state was applied
    final_state = state.get_state()
    assert final_state['score'] == 100
    assert final_state['health'] == 50
    assert final_state['game_over'] is True


def test_tank_and_projectile_initialization():
    """
    Test that Tank and Projectile can be initialized with default and custom positions.
    """
    # Test default initialization
    tank = Tank()
    projectile = Projectile()
    
    assert tank._position == (0.0, 0.0)
    assert projectile._position == (0.0, 0.0)
    
    # Test custom initialization
    tank_custom = Tank((10.0, 20.0))
    projectile_custom = Projectile((30.0, 40.0))
    
    assert tank_custom._position == (10.0, 20.0)
    assert projectile_custom._position == (30.0, 40.0)


def test_game_run_method():
    """
    Test that the Game.run() method executes without raising exceptions.
    
    This test ensures that the main game loop can execute without errors,
    verifying the integration of all components.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        # If we reach here, the run method executed successfully
        assert True
    except Exception as e:
        # If an exception occurred, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")