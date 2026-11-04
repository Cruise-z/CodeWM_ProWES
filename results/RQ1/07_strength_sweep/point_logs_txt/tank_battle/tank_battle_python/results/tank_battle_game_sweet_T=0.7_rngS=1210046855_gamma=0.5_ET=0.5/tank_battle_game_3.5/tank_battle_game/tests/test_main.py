"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can be instantiated and has movement capability."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify initialization
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0
    
    # Verify that move method exists
    assert hasattr(tank, 'move')
    # Since move is currently a stub, we just verify it's callable
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """Test that the Projectile class can be instantiated and has movement capability."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # Verify initialization
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (1.0, 2.0)
    
    # Verify that move method exists
    assert hasattr(projectile, 'move')
    # Since move is currently a stub, we just verify it's callable
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """Test that the Collision class can be instantiated and has detection capability."""
    collision = Collision()
    
    # Verify that detect method exists
    assert hasattr(collision, 'detect')
    # Since detect is currently a stub, we just verify it's callable
    assert callable(getattr(collision, 'detect'))


def test_game_state_management():
    """Test that the State class can be instantiated and manages game state properly."""
    state = State()
    
    # Verify initialization
    expected_state = {
        "score": 0,
        "health": 100,
        "level": 1,
        "game_over": False,
        "winner": None
    }
    assert state.get_state() == expected_state
    
    # Verify that update method exists
    assert hasattr(state, 'update')
    # Since update is currently a stub, we just verify it's callable
    assert callable(getattr(state, 'update'))
    
    # Verify other methods exist
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'update_health')
    assert hasattr(state, 'next_level')


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring all modules can be imported and used together."""
    # Import all modules to ensure they can be imported
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify they work together
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are all correctly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify that the game contains all expected components
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state