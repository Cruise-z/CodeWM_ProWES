"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly initialized in Game."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that Tank can be instantiated and has move method."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    assert tank is not None
    assert hasattr(tank, 'move')
    # Call the method to ensure it exists and doesn't crash
    tank.move()


def test_projectile_movement():
    """Test that Projectile can be instantiated and has move method."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    assert projectile is not None
    assert hasattr(projectile, 'move')
    # Call the method to ensure it exists and doesn't crash
    projectile.move()


def test_collision_detection():
    """Test that Collision can be instantiated and has detect method."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, 'detect')
    
    # Create simple test objects
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.0, 0.0))
    
    # Call the method to ensure it exists and doesn't crash
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)


def test_state_management():
    """Test that State can be instantiated and has update and get_state methods."""
    state = State()
    assert state is not None
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    
    # Call the methods to ensure they exist and don't crash
    state.update()
    state_data = state.get_state()
    assert isinstance(state_data, dict)


def test_runtime_wiring():
    """Test basic runtime wiring by running the game's run method."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")